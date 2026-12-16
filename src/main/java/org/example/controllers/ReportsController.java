package org.example.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.dao.InvoiceDAO;
import org.example.dao.RepairDAO;
import org.example.dao.SparePartDAO;
import org.example.model.Invoice;
import org.example.model.Repair;
import org.example.model.SparePart;
import org.example.util.NavigationUtil;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.logging.Logger;

import static javafx.scene.control.TableView.CONSTRAINED_RESIZE_POLICY;

public class ReportsController {

    private static final Logger logger = Logger.getLogger(ReportsController.class.getName());
    private static final String STATUS_COLLECTED = "Collected";

    @FXML private DatePicker dpFrom;
    @FXML private DatePicker dpTo;

    @FXML private Label lblTotalRevenue;
    @FXML private Label lblTotalRepairs;
    @FXML private Label lblCompletedRepairs;

    @FXML private TableView<SparePart> tblLowStock;
    @FXML private TableColumn<SparePart, String> colPartName;
    @FXML private TableColumn<SparePart, Integer> colStockQty;

    @FXML private BarChart<String, Number> barChart;

    private final InvoiceDAO invoiceDAO = new InvoiceDAO();
    private final RepairDAO repairDAO = new RepairDAO();
    private final SparePartDAO sparePartDAO = new SparePartDAO();

    @FXML
    public void initialize() {
        tblLowStock.setColumnResizePolicy(CONSTRAINED_RESIZE_POLICY);

        colPartName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colStockQty.setCellValueFactory(new PropertyValueFactory<>("stockQty"));

        dpFrom.setValue(LocalDate.now(ZoneId.systemDefault()).minusMonths(1));
        dpTo.setValue(LocalDate.now(ZoneId.systemDefault()));

        handleGenerateReport();
    }

    @FXML
    private void handleGenerateReport() {
        List<Repair> repairs = repairDAO.findAll();
        long totalRepairs = repairs.size();
        long completedRepairs = repairs.stream()
                .filter(r -> STATUS_COLLECTED.equals(r.getStatus()))
                .count();

        BigDecimal totalRevenue = invoiceDAO.findAll().stream()
                .map(Invoice::getGrandTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        lblTotalRepairs.setText(String.valueOf(totalRepairs));
        lblCompletedRepairs.setText(String.valueOf(completedRepairs));
        lblTotalRevenue.setText("Rs. " + totalRevenue.setScale(2));

        List<SparePart> lowStock = sparePartDAO.findLowStock();
        tblLowStock.setItems(FXCollections.observableArrayList(lowStock));

        barChart.getData().clear();
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Repair Status");

        series.getData().add(new XYChart.Data<>("Received", repairDAO.countByStatus("Received")));
        series.getData().add(new XYChart.Data<>("Diagnosing", repairDAO.countByStatus("Diagnosing")));
        series.getData().add(new XYChart.Data<>("In Progress", repairDAO.countByStatus("In Progress")));
        series.getData().add(new XYChart.Data<>("Ready", repairDAO.countByStatus("Ready for Collection")));
        series.getData().add(new XYChart.Data<>(STATUS_COLLECTED, repairDAO.countByStatus(STATUS_COLLECTED)));
        series.getData().add(new XYChart.Data<>("Cancelled", repairDAO.countByStatus("Cancelled")));

        barChart.getData().add(series);
    }

    private void navigateTo(String fxmlPath, String title) {
        Stage stage = (Stage) dpFrom.getScene().getWindow();
        NavigationUtil.navigateTo(fxmlPath, title, stage);
    }

    @FXML
    private void handleLogout() {
        try {
            Stage stage = (Stage) dpFrom.getScene().getWindow();
            NavigationUtil.navigateTo("/view/Login.fxml", "Login", stage);
        } catch (Exception e) {
            logger.severe("Logout error: " + e.getMessage());
        }
    }

    @FXML private void goToDashboard() { navigateTo("/view/Dashboard.fxml", "Dashboard"); }
    @FXML private void goToCustomers() { navigateTo("/view/Customer.fxml", "Customers"); }
    @FXML private void goToDeviceIntake() { navigateTo("/view/DeviceIntake.fxml", "Device Intake"); }
    @FXML private void goToRepairManagement() { navigateTo("/view/RepairManagement.fxml", "Repair Management"); }
    @FXML private void goToSpareParts() { navigateTo("/view/SpareParts.fxml", "Spare Parts"); }
    @FXML private void goToPartsAllocation() { navigateTo("/view/PartsAllocation.fxml", "Parts Allocation"); }
    @FXML private void goToInvoice() { navigateTo("/view/Invoice.fxml", "Invoice & Payment"); }
    @FXML private void goToRepairHistory() { navigateTo("/view/RepairHistory.fxml", "Repair History"); }
    @FXML private void goToReports() { /* මේකේ ඉන්න නිසා */ }
}