package org.example.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.dao.InvoiceDAO;
import org.example.dao.RepairDAO;
import org.example.dao.SparePartDAO;
import org.example.model.Repair;
import org.example.model.SparePart;
import org.example.util.NavigationUtil;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class ReportsController {

    @FXML private DatePicker dpFrom, dpTo;
    @FXML private Label lblTotalRevenue, lblTotalRepairs, lblCompletedRepairs;
    @FXML private TableView<SparePart> tblLowStock;
    @FXML private TableColumn<SparePart, String> colPartName;
    @FXML private TableColumn<SparePart, Integer> colStockQty;
    @FXML private BarChart<String, Number> barChart;

    private final InvoiceDAO invoiceDAO = new InvoiceDAO();
    private final RepairDAO repairDAO = new RepairDAO();
    private final SparePartDAO sparePartDAO = new SparePartDAO();

    @FXML
    public void initialize() {
        colPartName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colStockQty.setCellValueFactory(new PropertyValueFactory<>("stockQty"));

        dpFrom.setValue(LocalDate.now().minusMonths(1));
        dpTo.setValue(LocalDate.now());

        handleGenerateReport();
    }

    @FXML
    private void handleGenerateReport() {
        List<Repair> repairs = repairDAO.findAll();
        long totalRepairs = repairs.size();
        long completedRepairs = repairs.stream().filter(r -> "Collected".equals(r.getStatus())).count();

        BigDecimal totalRevenue = invoiceDAO.findAll().stream()
                .map(inv -> inv.getGrandTotal())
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
        series.getData().add(new XYChart.Data<>("Collected", repairDAO.countByStatus("Collected")));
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
            stage.close();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/Login.fxml"));
            Parent root = loader.load();
            Stage loginStage = new Stage();
            loginStage.setTitle("ReTech - Login");
            loginStage.setScene(new Scene(root));
            loginStage.show();
        } catch (Exception e) {
            e.printStackTrace();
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
    @FXML private void goToReports() { /* මේකේ ඉන්න නිසා මොකුත් නෑ */ }
}