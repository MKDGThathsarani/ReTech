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
import java.util.List;

public class RepairManagementController {

    @FXML private ComboBox<String> cmbFilter, cmbStatus;
    @FXML private TextField txtSearch, txtCharge;
    @FXML private TextArea txtDiagnosis;
    @FXML private TableView<Repair> tblRepairs;
    @FXML private TableColumn<Repair, String> colId, colCustomer, colDevice, colStatus, colTechnician;

    private final RepairDAO dao = new RepairDAO();
    private Repair selectedRepair;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("repairId"));
        colCustomer.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        colDevice.setCellValueFactory(new PropertyValueFactory<>("deviceType"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colTechnician.setCellValueFactory(new PropertyValueFactory<>("technician"));

        cmbFilter.setItems(FXCollections.observableArrayList("All", "Received", "Diagnosing", "In Progress", "Ready for Collection", "Collected"));
        cmbFilter.setValue("All");
        cmbStatus.setItems(cmbFilter.getItems());

        cmbFilter.valueProperty().addListener((obs, old, val) -> loadTable());
        txtSearch.textProperty().addListener((obs, old, val) -> loadTable());

        tblRepairs.getSelectionModel().selectedItemProperty().addListener((obs, old, val) -> {
            selectedRepair = val;
            if (val != null) {
                txtDiagnosis.setText(val.getDiagnosis());
                txtCharge.setText(val.getFinalCharge() != null ? val.getFinalCharge().toString() : "");
                cmbStatus.setValue(val.getStatus());
            }
        });
        loadTable();
    }

    private void loadTable() {
        List<Repair> all = dao.findAll();
        tblRepairs.setItems(FXCollections.observableArrayList(all));
    }

    @FXML
    private void handleUpdate() {
        if (selectedRepair == null) { showAlert("Error", "Select a repair first!"); return; }
        selectedRepair.setDiagnosis(txtDiagnosis.getText());
        selectedRepair.setStatus(cmbStatus.getValue());
        if (!txtCharge.getText().isEmpty()) selectedRepair.setFinalCharge(new BigDecimal(txtCharge.getText()));
        dao.update(selectedRepair);
        loadTable();
        showAlert("Success", "Repair Updated!");
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    // Navigation Methods
    private void navigateTo(String fxmlPath, String title) {
        Stage stage = (Stage) tblRepairs.getScene().getWindow();
        NavigationUtil.navigateTo(fxmlPath, title, stage);
    }

    @FXML
    private void handleLogout() {
        try {
            Stage stage = (Stage) tblRepairs.getScene().getWindow();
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
    @FXML private void goToSpareParts() { navigateTo("/view/SpareParts.fxml", "Spare Parts"); }
    @FXML private void goToPartsAllocation() { navigateTo("/view/PartsAllocation.fxml", "Parts Allocation"); }
    @FXML private void goToInvoice() { navigateTo("/view/Invoice.fxml", "Invoice & Payment"); }
    @FXML private void goToRepairHistory() { navigateTo("/view/RepairHistory.fxml", "Repair History"); }
    @FXML private void goToReports() { navigateTo("/view/Reports.fxml", "Reports"); }
}