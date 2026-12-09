package org.example.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.dao.RepairDAO;
import org.example.model.Repair;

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
        // Setup Columns
        colId.setCellValueFactory(new PropertyValueFactory<>("repairId"));
        colCustomer.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        colDevice.setCellValueFactory(new PropertyValueFactory<>("deviceType"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colTechnician.setCellValueFactory(new PropertyValueFactory<>("technician"));

        // Setup Combos
        cmbFilter.setItems(FXCollections.observableArrayList("All", "Received", "Diagnosing", "In Progress", "Ready for Collection", "Collected"));
        cmbFilter.setValue("All");
        cmbStatus.setItems(cmbFilter.getItems());

        // Listeners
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
        // පසුව filter logic එක මෙතනට දාමු
        tblRepairs.setItems(FXCollections.observableArrayList(all));
    }

    @FXML
    private void handleUpdate() {
        if (selectedRepair == null) {
            showAlert("Error", "Select a repair first!");
            return;
        }
        selectedRepair.setDiagnosis(txtDiagnosis.getText());
        selectedRepair.setStatus(cmbStatus.getValue());
        if (!txtCharge.getText().isEmpty()) {
            selectedRepair.setFinalCharge(new BigDecimal(txtCharge.getText()));
        }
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
}