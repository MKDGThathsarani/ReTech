package org.example.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.dao.RepairDAO;
import org.example.model.Repair;
import org.example.util.NavigationUtil;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.logging.Logger;

public class RepairHistoryController {

    private static final Logger logger = Logger.getLogger(RepairHistoryController.class.getName());

    @FXML private DatePicker dpFrom;
    @FXML private DatePicker dpTo;
    @FXML private ComboBox<String> cmbStatus;

    @FXML private TableView<Repair> tblHistory;
    @FXML private TableColumn<Repair, String> colRepairId;
    @FXML private TableColumn<Repair, String> colCustomer;
    @FXML private TableColumn<Repair, String> colDevice;
    @FXML private TableColumn<Repair, String> colCompleted;
    @FXML private TableColumn<Repair, String> colStatus;
    @FXML private TableColumn<Repair, BigDecimal> colAmount;

    private final RepairDAO repairDAO = new RepairDAO();

    @FXML
    public void initialize() {
        tblHistory.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        colRepairId.setCellValueFactory(new PropertyValueFactory<>("repairId"));
        colCustomer.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        colDevice.setCellValueFactory(new PropertyValueFactory<>("deviceType"));
        colCompleted.setCellValueFactory(new PropertyValueFactory<>("receivedDate"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        cmbStatus.setItems(FXCollections.observableArrayList("All", "Collected", "Cancelled"));
        cmbStatus.setValue("Collected");

        dpFrom.setValue(LocalDate.now(ZoneId.systemDefault()).minusMonths(1));
        dpTo.setValue(LocalDate.now(ZoneId.systemDefault()));

        loadData();
    }

    @FXML
    private void handleSearch() { loadData(); }

    private void loadData() {
        List<Repair> repairs = repairDAO.findAll();
        tblHistory.setItems(FXCollections.observableArrayList(repairs));

        // Total Amount column එකට invoice එකෙන් grandTotal දාන්න
        colAmount.setCellValueFactory(cellData -> {
            Repair r = cellData.getValue();
            org.example.model.Invoice inv = new org.example.dao.InvoiceDAO().findByRepair(r.getRepairId());
            if (inv != null) {
                return new javafx.beans.property.SimpleObjectProperty<>(inv.getGrandTotal());
            }
            return new javafx.beans.property.SimpleObjectProperty<>(java.math.BigDecimal.ZERO);
        });
    }

    private void navigateTo(String fxmlPath, String title) {
        Stage stage = (Stage) tblHistory.getScene().getWindow();
        NavigationUtil.navigateTo(fxmlPath, title, stage);
    }

    @FXML
    private void handleLogout() {
        try {
            Stage stage = (Stage) tblHistory.getScene().getWindow();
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
    @FXML private void goToRepairHistory() { /* මේකේ ඉන්න නිසා */ }
    @FXML private void goToReports() { navigateTo("/view/Reports.fxml", "Reports"); }
}