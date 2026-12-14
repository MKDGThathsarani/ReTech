package org.example.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.dao.CustomerDAO;
import org.example.model.Customer;
import org.example.util.NavigationUtil;

public class CustomerController {

    @FXML private TextField txtCustomerId, txtName, txtEmail, txtPhone, txtAddress, txtSearch;
    @FXML private TableView<Customer> tblCustomers;
    @FXML private TableColumn<Customer, String> colId, colName, colEmail, colPhone, colAddress;

    private final CustomerDAO dao = new CustomerDAO();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));

        tblCustomers.getSelectionModel().selectedItemProperty().addListener((obs, old, newVal) -> {
            if (newVal != null) {
                txtCustomerId.setText(newVal.getCustomerId());
                txtName.setText(newVal.getName());
                txtEmail.setText(newVal.getEmail());
                txtPhone.setText(newVal.getPhone());
                txtAddress.setText(newVal.getAddress());
            }
        });

        generateNewId();
        loadTable();
    }

    private void generateNewId() {
        int count = dao.findAll().size();
        txtCustomerId.setText("CUST" + String.format("%03d", count + 1));
        txtCustomerId.setEditable(false);
    }

    private void loadTable() {
        tblCustomers.setItems(FXCollections.observableArrayList(dao.findAll()));
    }

    @FXML
    private void handleAdd() {
        if (txtName.getText().isEmpty()) {
            showAlert("Error", "Name is required!");
            return;
        }
        Customer c = new Customer(
                txtCustomerId.getText(), txtName.getText(), txtEmail.getText(),
                txtPhone.getText(), txtAddress.getText()
        );
        dao.save(c);
        loadTable();
        handleClear();
        showAlert("Success", "Customer Added!");
    }

    @FXML
    private void handleUpdate() {
        Customer selected = tblCustomers.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Error", "Select a customer first!");
            return;
        }
        selected.setName(txtName.getText());
        selected.setEmail(txtEmail.getText());
        selected.setPhone(txtPhone.getText());
        selected.setAddress(txtAddress.getText());
        dao.update(selected);
        loadTable();
        showAlert("Success", "Customer Updated!");
    }

    @FXML
    private void handleDelete() {
        Customer selected = tblCustomers.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Error", "Select a customer first!");
            return;
        }
        dao.delete(selected.getCustomerId());
        loadTable();
        handleClear();
        showAlert("Success", "Customer Deleted!");
    }

    @FXML
    private void handleClear() {
        txtName.clear();
        txtEmail.clear();
        txtPhone.clear();
        txtAddress.clear();
        tblCustomers.getSelectionModel().clearSelection();
        generateNewId();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // Navigation methods
    private void navigateTo(String fxmlPath, String title) {
        Stage stage = (Stage) tblCustomers.getScene().getWindow();
        NavigationUtil.navigateTo(fxmlPath, title, stage);
    }

    @FXML
    private void handleLogout() {
        try {
            Stage stage = (Stage) tblCustomers.getScene().getWindow();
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
    @FXML private void goToDeviceIntake() { navigateTo("/view/DeviceIntake.fxml", "Device Intake"); }
    @FXML private void goToRepairManagement() { navigateTo("/view/RepairManagement.fxml", "Repair Management"); }
    @FXML private void goToSpareParts() { navigateTo("/view/SpareParts.fxml", "Spare Parts"); }
    @FXML private void goToPartsAllocation() { navigateTo("/view/PartsAllocation.fxml", "Parts Allocation"); }
    @FXML private void goToInvoice() { navigateTo("/view/Invoice.fxml", "Invoice & Payment"); }
    @FXML private void goToRepairHistory() { navigateTo("/view/RepairHistory.fxml", "Repair History"); }
    @FXML private void goToReports() { navigateTo("/view/Reports.fxml", "Reports"); }
    @FXML private void goToCustomers() { /* මේකේ ඉන්න නිසා මොකුත් නෑ */ }
}