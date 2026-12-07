package org.example.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.dao.CustomerDAO;
import org.example.model.Customer;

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
        // දැනට table එකේ තියෙන ගානට අනුව ID එකක් හදමු (CUST001, CUST002...)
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
}