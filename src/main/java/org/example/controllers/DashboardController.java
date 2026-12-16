package org.example.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import org.example.dao.CustomerDAO;
import org.example.dao.InvoiceDAO;
import org.example.dao.RepairDAO;
import org.example.dao.SparePartDAO;
import org.example.model.Repair;
import org.example.util.NavigationUtil;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class DashboardController {

    private static final Logger logger = Logger.getLogger(DashboardController.class.getName());

    private static final String STATUS_RECEIVED = "Received";
    private static final String STATUS_DIAGNOSING = "Diagnosing";
    private static final String STATUS_IN_PROGRESS = "In Progress";
    private static final String STATUS_READY = "Ready for Collection";
    private static final String STATUS_COLLECTED = "Collected";
    private static final String STATUS_CANCELLED = "Cancelled";

    @FXML private TableView<Repair> tblRepairs;
    @FXML private TableColumn<Repair, String> colId;
    @FXML private TableColumn<Repair, String> colCustomer;
    @FXML private TableColumn<Repair, String> colDevice;
    @FXML private TableColumn<Repair, String> colStatus;
    @FXML private PieChart pieChart;
    @FXML private VBox vboxLegend;

    @FXML private Label lblTotalCustomers;
    @FXML private Label lblActiveRepairs;
    @FXML private Label lblReady;
    @FXML private Label lblRevenue;
    @FXML private Label lblLowStock;
    @FXML private Label lblLastUpdated;

    @FXML private HBox lowStockAlertBox;
    @FXML private Label lblLowStockAlert;

    private final RepairDAO repairDAO = new RepairDAO();
    private final CustomerDAO customerDAO = new CustomerDAO();
    private final InvoiceDAO invoiceDAO = new InvoiceDAO();
    private final SparePartDAO sparePartDAO = new SparePartDAO();

    @FXML
    public void initialize() {
        logger.info("Dashboard Loaded Successfully!");
        setupTableColumns();
        loadAll();
    }

    private void setupTableColumns() {
        tblRepairs.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        colId.setCellValueFactory(new PropertyValueFactory<>("repairId"));
        colCustomer.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        colDevice.setCellValueFactory(new PropertyValueFactory<>("deviceType"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        colStatus.setCellFactory(col -> new TableCell<Repair, String>() {
            private final Label badge = new Label();

            @Override
            protected void updateItem(String status, boolean empty) {
                super.updateItem(status, empty);
                if (empty || status == null) {
                    setGraphic(null);
                    return;
                }
                badge.setText(status);
                badge.setStyle(getBadgeStyle(status));
                setGraphic(badge);
            }
        });
    }

    private String getBadgeStyle(String status) {
        String base = "-fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 3 10; -fx-background-radius: 12; -fx-text-fill: white;";
        switch (status) {
            case STATUS_COLLECTED: return base + "-fx-background-color: #2E9E5B;";
            case STATUS_READY: return base + "-fx-background-color: #E6A200;";
            case STATUS_IN_PROGRESS: return base + "-fx-background-color: #1E88E5;";
            case STATUS_DIAGNOSING: return base + "-fx-background-color: #1478C8;";
            case STATUS_CANCELLED: return base + "-fx-background-color: #D32F2F;";
            default: return base + "-fx-background-color: #E86A00;";
        }
    }

    @FXML
    private void handleRefresh() {
        logger.info("Refreshing dashboard...");
        loadAll();
    }

    private void loadAll() {
        loadCards();
        loadTable();
        loadPieChart();
        loadLastUpdated();
    }

    private void loadCards() {
        long totalCustomers = customerDAO.count();
        long activeRepairs = repairDAO.countActive();
        long ready = repairDAO.countReadyForCollection();
        BigDecimal revenue = invoiceDAO.revenueToday();
        int lowStockCount = sparePartDAO.findLowStock().size();

        lblTotalCustomers.setText(String.valueOf(totalCustomers));
        lblActiveRepairs.setText(String.valueOf(activeRepairs));
        lblReady.setText(String.valueOf(ready));
        lblRevenue.setText("Rs. " + revenue.setScale(2, RoundingMode.HALF_UP));
        lblLowStock.setText(String.valueOf(lowStockCount));

        if (lowStockCount > 0) {
            lblLowStockAlert.setText(lowStockCount + " spare parts are low in stock. Please restock.");
            lowStockAlertBox.setVisible(true);
            lowStockAlertBox.setManaged(true);
        } else {
            lowStockAlertBox.setVisible(false);
            lowStockAlertBox.setManaged(false);
        }
    }

    private void loadTable() {
        List<Repair> recent = repairDAO.findAll();
        if (recent.size() > 5) {
            recent = recent.subList(0, 5);
        }
        tblRepairs.setItems(FXCollections.observableArrayList(recent));
    }

    private void loadPieChart() {
        long receivedCount = repairDAO.countByStatus(STATUS_RECEIVED);
        long diagnosingCount = repairDAO.countByStatus(STATUS_DIAGNOSING);
        long inProgressCount = repairDAO.countByStatus(STATUS_IN_PROGRESS);
        long readyCount = repairDAO.countByStatus(STATUS_READY);
        long collectedCount = repairDAO.countByStatus(STATUS_COLLECTED);
        long cancelledCount = repairDAO.countByStatus(STATUS_CANCELLED);

        long total = receivedCount + diagnosingCount + inProgressCount + readyCount + collectedCount + cancelledCount;

        List<PieChart.Data> pieData = new ArrayList<>();
        if (receivedCount > 0) pieData.add(new PieChart.Data(STATUS_RECEIVED + " (" + receivedCount + ")", receivedCount));
        if (diagnosingCount > 0) pieData.add(new PieChart.Data(STATUS_DIAGNOSING + " (" + diagnosingCount + ")", diagnosingCount));
        if (inProgressCount > 0) pieData.add(new PieChart.Data(STATUS_IN_PROGRESS + " (" + inProgressCount + ")", inProgressCount));
        if (readyCount > 0) pieData.add(new PieChart.Data(STATUS_READY + " (" + readyCount + ")", readyCount));
        if (collectedCount > 0) pieData.add(new PieChart.Data(STATUS_COLLECTED + " (" + collectedCount + ")", collectedCount));
        if (cancelledCount > 0) pieData.add(new PieChart.Data(STATUS_CANCELLED + " (" + cancelledCount + ")", cancelledCount));

        pieChart.setData(FXCollections.observableArrayList(pieData));

        vboxLegend.getChildren().clear();
        if (receivedCount > 0) vboxLegend.getChildren().add(createLegend(STATUS_RECEIVED, receivedCount, total, "#E86A00"));
        if (diagnosingCount > 0) vboxLegend.getChildren().add(createLegend(STATUS_DIAGNOSING, diagnosingCount, total, "#1478C8"));
        if (inProgressCount > 0) vboxLegend.getChildren().add(createLegend(STATUS_IN_PROGRESS, inProgressCount, total, "#1E88E5"));
        if (readyCount > 0) vboxLegend.getChildren().add(createLegend(STATUS_READY, readyCount, total, "#E6A200"));
        if (collectedCount > 0) vboxLegend.getChildren().add(createLegend(STATUS_COLLECTED, collectedCount, total, "#2E9E5B"));
        if (cancelledCount > 0) vboxLegend.getChildren().add(createLegend(STATUS_CANCELLED, cancelledCount, total, "#D32F2F"));
    }

    private VBox createLegend(String status, long count, long total, String color) {
        double percent = (total == 0) ? 0 : (count * 100.0 / total);
        Circle dot = new Circle(5, Color.web(color));
        Label label = new Label(status + " (" + count + " - " + String.format("%.0f", percent) + "%)");
        label.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: " + color + ";");
        HBox hbox = new HBox(5, dot, label);
        hbox.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        return new VBox(hbox);
    }

    private void loadLastUpdated() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm a");
        lblLastUpdated.setText("Last updated: " + LocalDateTime.now(ZoneId.systemDefault()).format(fmt));
    }

    private void switchScene(String fxmlPath, String title) {
        try {
            Stage stage = (Stage) tblRepairs.getScene().getWindow();
            NavigationUtil.navigateTo(fxmlPath, title, stage);
        } catch (Exception e) {
            logger.severe("Navigation error: " + e.getMessage());
        }
    }

    @FXML private void goToCustomers() { switchScene("/view/Customer.fxml", "Customers"); }
    @FXML private void goToRepairManagement() { switchScene("/view/RepairManagement.fxml", "Repair Management"); }
    @FXML private void goToPartsAllocation() { switchScene("/view/PartsAllocation.fxml", "Parts Allocation"); }
    @FXML private void goToRepairHistory() { switchScene("/view/RepairHistory.fxml", "Repair History"); }
    @FXML private void goToDeviceIntake() { switchScene("/view/DeviceIntake.fxml", "Device Intake"); }
    @FXML private void goToSpareParts() { switchScene("/view/SpareParts.fxml", "Spare Parts"); }
    @FXML private void goToInvoice() { switchScene("/view/Invoice.fxml", "Invoice & Payment"); }
    @FXML private void goToReports() { switchScene("/view/Reports.fxml", "Reports"); }

    @FXML
    private void handleLogout() {
        try {
            Stage stage = (Stage) tblRepairs.getScene().getWindow();
            NavigationUtil.navigateTo("/view/Login.fxml", "Login", stage);
        } catch (Exception e) {
            logger.severe("Logout error: " + e.getMessage());
        }
    }

    @FXML
    private void goToDashboard() { /* already here */ }
}