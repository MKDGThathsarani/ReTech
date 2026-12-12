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
import java.util.List;

public class RepairHistoryController {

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
        colRepairId.setCellValueFactory(new PropertyValueFactory<>("repairId"));
        colCustomer.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        colDevice.setCellValueFactory(new PropertyValueFactory<>("deviceType"));
        colCompleted.setCellValueFactory(new PropertyValueFactory<>("receivedDate"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        cmbStatus.setItems(FXCollections.observableArrayList("All", "Collected", "Cancelled"));
        cmbStatus.setValue("Collected");

        // Time zone එක explicit කරලා දෙනවා (System Default)
        dpFrom.setValue(LocalDate.now(java.time.ZoneId.systemDefault()).minusMonths(1));
        dpTo.setValue(LocalDate.now(java.time.ZoneId.systemDefault()));

        loadData();
    }

    @FXML
    private void handleSearch() {
        loadData();
    }

    private void loadData() {
        List<Repair> repairs = repairDAO.findAll();
        tblHistory.setItems(FXCollections.observableArrayList(repairs));
    }

    // Navigation
    private void navigateTo(String fxmlPath, String title) {
        Stage stage = (Stage) tblHistory.getScene().getWindow();
        NavigationUtil.navigateTo(fxmlPath, title, stage);
    }

    @FXML private void goToDashboard() { navigateTo("/view/Dashboard.fxml", "Dashboard"); }
    @FXML private void goToCustomers() { navigateTo("/view/Customer.fxml", "Customers"); }
    @FXML private void goToDeviceIntake() { navigateTo("/view/DeviceIntake.fxml", "Device Intake"); }
    @FXML private void goToRepairManagement() { navigateTo("/view/RepairManagement.fxml", "Repair Management"); }
    @FXML private void goToSpareParts() { navigateTo("/view/SpareParts.fxml", "Spare Parts"); }
    @FXML private void goToPartsAllocation() { navigateTo("/view/PartsAllocation.fxml", "Parts Allocation"); }
    @FXML private void goToInvoice() { navigateTo("/view/Invoice.fxml", "Invoice & Payment"); }
    @FXML private void goToReports() { navigateTo("/view/Reports.fxml", "Reports"); }
}