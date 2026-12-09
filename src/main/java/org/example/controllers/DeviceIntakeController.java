package org.example.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.dao.CustomerDAO;
import org.example.model.Customer;
import org.example.model.Repair;
import org.example.util.HibernateUtil;
import org.hibernate.Session;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class DeviceIntakeController {

    @FXML private TextField txtRepairId, txtBrand, txtModel, txtSerial, txtCharge;
    @FXML private ComboBox<Customer> cmbCustomer;
    @FXML private ComboBox<String> cmbDeviceType;
    @FXML private ComboBox<String> cmbTechnician;
    @FXML private DatePicker dpReceived, dpEstimated;
    @FXML private TextArea txtFault;
    @FXML private Button btnClear, btnRegister;

    private final CustomerDAO customerDAO = new CustomerDAO();

    @FXML
    public void initialize() {
        // 1. Customer ලාව load කරන්න
        List<Customer> customers = customerDAO.findAll();
        cmbCustomer.setItems(FXCollections.observableArrayList(customers));

        // 2. Device Types සහ Technicians දෙන්න
        cmbDeviceType.setItems(FXCollections.observableArrayList(
                "Smartphone", "Laptop", "Tablet", "Desktop", "Printer", "Other"));
        cmbTechnician.setItems(FXCollections.observableArrayList(
                "Sarath", "Kamal", "Nimal", "Sunil"));

        // 3. අද දිනය සහ ඊළඟ දින 3 දෙන්න
        dpReceived.setValue(LocalDate.now());
        dpEstimated.setValue(LocalDate.now().plusDays(3));

        // 4. අලුත් Repair ID එකක් හදන්න
        generateNewRepairId();
    }

    private void generateNewRepairId() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Long count = session.createQuery("select count(*) from Repair", Long.class).uniqueResult();
            txtRepairId.setText("REP-" + (count + 1));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleRegister() {
        try {
            // Validation
            if (cmbCustomer.getValue() == null) {
                showAlert("Error", "Please select a customer!");
                return;
            }
            if (txtBrand.getText().isEmpty() || txtModel.getText().isEmpty()) {
                showAlert("Error", "Brand and Model are required!");
                return;
            }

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

            if (!txtCharge.getText().isEmpty()) {
                repair.setEstCharge(new BigDecimal(txtCharge.getText()));
            }

            // Save to Database
            try (Session session = HibernateUtil.getSessionFactory().openSession()) {
                session.beginTransaction();
                session.persist(repair);
                session.getTransaction().commit();
            }

            showAlert("Success", "Repair registered successfully!");
            handleClear();

        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error", "Something went wrong: " + e.getMessage());
        }
    }

    @FXML
    private void handleClear() {
        cmbCustomer.getSelectionModel().clearSelection();
        cmbDeviceType.getSelectionModel().clearSelection();
        cmbTechnician.getSelectionModel().clearSelection();
        txtBrand.clear();
        txtModel.clear();
        txtSerial.clear();
        txtCharge.clear();
        txtFault.clear();
        dpReceived.setValue(LocalDate.now());
        dpEstimated.setValue(LocalDate.now().plusDays(3));
        generateNewRepairId();
    }

    // Sidebar Navigation
    @FXML
    private void goToDashboard() {
        // අපි පස්සේ හදමු
    }

    @FXML
    private void goToCustomers() {
        // අපි පස්සේ හදමු
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}