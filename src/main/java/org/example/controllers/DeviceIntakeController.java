package org.example.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.dao.CustomerDAO;
import org.example.model.Customer;
import org.example.model.Repair;
import org.example.util.HibernateUtil;
import org.example.util.NavigationUtil;
import org.hibernate.Session;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DeviceIntakeController {

    private static final Logger logger = Logger.getLogger(DeviceIntakeController.class.getName());
    private static final String TITLE_ERROR = "Error";
    private static final String TITLE_SUCCESS = "Success";

    @FXML private TextField txtRepairId;
    @FXML private TextField txtBrand;
    @FXML private TextField txtModel;
    @FXML private TextField txtSerial;
    @FXML private TextField txtCharge;

    @FXML private ComboBox<Customer> cmbCustomer;
    @FXML private ComboBox<String> cmbDeviceType;
    @FXML private ComboBox<String> cmbTechnician;

    @FXML private DatePicker dpReceived;
    @FXML private DatePicker dpEstimated;

    @FXML private TextArea txtFault;
    @FXML private Button btnClear;
    @FXML private Button btnRegister;

    private final CustomerDAO customerDAO = new CustomerDAO();

    @FXML
    public void initialize() {
        List<Customer> customers = customerDAO.findAll();
        cmbCustomer.setItems(FXCollections.observableArrayList(customers));
        cmbDeviceType.setItems(FXCollections.observableArrayList("Smartphone", "Laptop", "Tablet", "Desktop", "Printer", "Other"));
        cmbTechnician.setItems(FXCollections.observableArrayList("Sarath", "Kamal", "Nimal", "Sunil"));

        dpReceived.setValue(LocalDate.now(ZoneId.systemDefault()));
        dpEstimated.setValue(LocalDate.now(ZoneId.systemDefault()).plusDays(3));
        generateNewRepairId();
    }

    private void generateNewRepairId() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Long count = session.createQuery("select count(*) from Repair", Long.class).uniqueResult();
            txtRepairId.setText("REP-" + (count + 1));
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error generating repair ID: {0}", e.getMessage());
        }
    }

    @FXML
    private void handleRegister() {
        try {
            if (cmbCustomer.getValue() == null) { showAlert(TITLE_ERROR, "Please select a customer!"); return; }
            if (txtBrand.getText().isEmpty() || txtModel.getText().isEmpty()) { showAlert(TITLE_ERROR, "Brand and Model are required!"); return; }

            Repair repair = new Repair();
            repair.setRepairId(txtRepairId.getText());
            repair.setCustomerId(cmbCustomer.getValue().getCustomerId());
            repair.setDeviceType(cmbDeviceType.getValue());
            repair.setBrand(txtBrand.getText());
            repair.setModel(txtModel.getText());
            repair.setSerialNo(txtSerial.getText());
            repair.setReceivedDate(dpReceived.getValue());
            repair.setEstCompletionDate(dpEstimated.getValue());
            repair.setTechnician(cmbTechnician.getValue());
            repair.setFault(txtFault.getText());
            if (!txtCharge.getText().isEmpty()) repair.setEstCharge(new BigDecimal(txtCharge.getText()));

            try (Session session = HibernateUtil.getSessionFactory().openSession()) {
                session.beginTransaction();
                session.persist(repair);
                session.getTransaction().commit();
            }
            showAlert(TITLE_SUCCESS, "Repair registered successfully!");
            handleClear();
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error registering repair: {0}", e.getMessage());
            showAlert(TITLE_ERROR, "Something went wrong: " + e.getMessage());
        }
    }

    @FXML
    private void handleClear() {
        cmbCustomer.getSelectionModel().clearSelection();
        cmbDeviceType.getSelectionModel().clearSelection();
        cmbTechnician.getSelectionModel().clearSelection();
        txtBrand.clear(); txtModel.clear(); txtSerial.clear(); txtCharge.clear(); txtFault.clear();
        dpReceived.setValue(LocalDate.now(ZoneId.systemDefault()));
        dpEstimated.setValue(LocalDate.now(ZoneId.systemDefault()).plusDays(3));
        generateNewRepairId();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void navigateTo(String fxmlPath, String title) {
        Stage stage = (Stage) txtBrand.getScene().getWindow();
        NavigationUtil.navigateTo(fxmlPath, title, stage);
    }

    @FXML
    private void handleLogout() {
        try {
            Stage stage = (Stage) txtBrand.getScene().getWindow();
            NavigationUtil.navigateTo("/view/Login.fxml", "Login", stage);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Logout error: {0}", e.getMessage());
        }
    }

    @FXML private void goToDashboard() { navigateTo("/view/Dashboard.fxml", "Dashboard"); }
    @FXML private void goToCustomers() { navigateTo("/view/Customer.fxml", "Customers"); }
    @FXML private void goToDeviceIntake() { /* මේකේ ඉන්න නිසා */ }
    @FXML private void goToRepairManagement() { navigateTo("/view/RepairManagement.fxml", "Repair Management"); }
    @FXML private void goToSpareParts() { navigateTo("/view/SpareParts.fxml", "Spare Parts"); }
    @FXML private void goToPartsAllocation() { navigateTo("/view/PartsAllocation.fxml", "Parts Allocation"); }
    @FXML private void goToInvoice() { navigateTo("/view/Invoice.fxml", "Invoice & Payment"); }
    @FXML private void goToRepairHistory() { navigateTo("/view/RepairHistory.fxml", "Repair History"); }
    @FXML private void goToReports() { navigateTo("/view/Reports.fxml", "Reports"); }
}