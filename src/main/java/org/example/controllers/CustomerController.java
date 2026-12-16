package org.example.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.dao.CustomerDAO;
import org.example.model.Customer;
import org.example.util.NavigationUtil;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CustomerController {

    private static final Logger logger = Logger.getLogger(CustomerController.class.getName());
    private static final String TITLE_SUCCESS = "Success";
    private static final String TITLE_ERROR = "Error";

    @FXML private TextField txtCustomerId;
    @FXML private TextField txtName;
    @FXML private TextField txtEmail;
    @FXML private TextField txtPhone;
    @FXML private TextField txtAddress;
    @FXML private TextField txtSearch;

    @FXML private TableView<Customer> tblCustomers;

    @FXML private TableColumn<Customer, String> colId;
    @FXML private TableColumn<Customer, String> colName;
    @FXML private TableColumn<Customer, String> colEmail;
    @FXML private TableColumn<Customer, String> colPhone;
    @FXML private TableColumn<Customer, String> colAddress;

    private final CustomerDAO dao = new CustomerDAO();

    @FXML
    public void initialize() {
        tblCustomers.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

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

        // Search listener
        txtSearch.textProperty().addListener((obs, old, val) -> loadTable(val));

        generateNewId();
        loadTable("");
    }

    private void generateNewId() {
        int count = dao.findAll().size();
        txtCustomerId.setText("CUST" + String.format("%03d", count + 1));
        txtCustomerId.setEditable(false);
    }

    private void loadTable(String keyword) {
        List<Customer> all = dao.findAll();

        if (keyword == null || keyword.isBlank()) {
            tblCustomers.setItems(FXCollections.observableArrayList(all));
        } else {
            String kw = keyword.toLowerCase();
            List<Customer> filtered = all.stream()
                    .filter(c -> c.getCustomerId().toLowerCase().contains(kw)
                            || c.getName().toLowerCase().contains(kw)
                            || (c.getEmail() != null && c.getEmail().toLowerCase().contains(kw))
                            || (c.getPhone() != null && c.getPhone().contains(kw)))
                    .toList();
            tblCustomers.setItems(FXCollections.observableArrayList(filtered));
        }
    }

    @FXML
    private void handleAdd() {
        if (txtName.getText().isEmpty()) { showAlert(TITLE_ERROR, "Name is required!"); return; }
        Customer c = new Customer(txtCustomerId.getText(), txtName.getText(), txtEmail.getText(), txtPhone.getText(), txtAddress.getText());
        dao.save(c);
        loadTable("");
        handleClear();
        showAlert(TITLE_SUCCESS, "Customer Added!");
    }

    @FXML
    private void handleUpdate() {
        Customer selected = tblCustomers.getSelectionModel().getSelectedItem();
        if (selected == null) { showAlert(TITLE_ERROR, "Select a customer first!"); return; }
        selected.setName(txtName.getText());
        selected.setEmail(txtEmail.getText());
        selected.setPhone(txtPhone.getText());
        selected.setAddress(txtAddress.getText());
        dao.update(selected);
        loadTable("");
        showAlert(TITLE_SUCCESS, "Customer Updated!");
    }

    @FXML
    private void handleDelete() {
        Customer selected = tblCustomers.getSelectionModel().getSelectedItem();
        if (selected == null) { showAlert(TITLE_ERROR, "Select a customer first!"); return; }
        dao.delete(selected.getCustomerId());
        loadTable("");
        handleClear();
        showAlert(TITLE_SUCCESS, "Customer Deleted!");
    }

    @FXML
    private void handleClear() {
        txtName.clear(); txtEmail.clear(); txtPhone.clear(); txtAddress.clear();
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

    private void navigateTo(String fxmlPath, String title) {
        Stage stage = (Stage) tblCustomers.getScene().getWindow();
        NavigationUtil.navigateTo(fxmlPath, title, stage);
    }

    @FXML
    private void handleLogout() {
        try {
            Stage stage = (Stage) tblCustomers.getScene().getWindow();
            NavigationUtil.navigateTo("/view/Login.fxml", "Login", stage);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Logout error: {0}", e.getMessage());
        }
    }



    @FXML private void goToDashboard() { navigateTo("/view/Dashboard.fxml", "Dashboard"); }
    @FXML private void goToCustomers() { /* මේකේ ඉන්න නිසා */ }
    @FXML private void goToDeviceIntake() { navigateTo("/view/DeviceIntake.fxml", "Device Intake"); }
    @FXML private void goToRepairManagement() { navigateTo("/view/RepairManagement.fxml", "Repair Management"); }
    @FXML private void goToSpareParts() { navigateTo("/view/SpareParts.fxml", "Spare Parts"); }
    @FXML private void goToPartsAllocation() { navigateTo("/view/PartsAllocation.fxml", "Parts Allocation"); }
    @FXML private void goToInvoice() { navigateTo("/view/Invoice.fxml", "Invoice & Payment"); }
    @FXML private void goToRepairHistory() { navigateTo("/view/RepairHistory.fxml", "Repair History"); }
    @FXML private void goToReports() { navigateTo("/view/Reports.fxml", "Reports"); }
}