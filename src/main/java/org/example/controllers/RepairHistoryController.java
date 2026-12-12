package org.example.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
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

    @FXML private DatePicker dpFrom, dpTo;
    @FXML private ComboBox<String> cmbStatus;
    @FXML private TableView<Repair> tblHistory;
    @FXML private TableColumn<Repair, String> colRepairId, colCustomer, colDevice, colCompleted, colStatus;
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
        dpFrom.setValue(LocalDate.now().minusMonths(1));
        dpTo.setValue(LocalDate.now());

        loadData();
    }

    @FXML
    private void handleSearch() { loadData(); }

    private void loadData() {
        List<Repair> repairs = repairDAO.findAll();
        tblHistory.setItems(FXCollections.observableArrayList(repairs));
    }

    // Navigation Methods
    private void navigateTo(String fxmlPath, String title) {
        Stage stage = (Stage) tblHistory.getScene().getWindow();
        NavigationUtil.navigateTo(fxmlPath, title, stage);
    }

    @FXML
    private void handleLogout() {
        try {
            Stage stage = (Stage) tblHistory.getScene().getWindow();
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
    @FXML private void goToRepairHistory() { /* මේකේ ඉන්න නිසා මොකුත් නෑ */ }
    @FXML private void goToReports() { navigateTo("/view/Reports.fxml", "Reports"); }
}