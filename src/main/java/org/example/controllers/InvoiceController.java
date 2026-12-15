package org.example.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.dao.InvoiceDAO;
import org.example.dao.RepairDAO;
import org.example.model.Invoice;
import org.example.model.Repair;
import org.example.model.RepairPart;
import org.example.util.HibernateUtil;
import org.example.util.NavigationUtil;
import org.hibernate.Session;

import java.math.BigDecimal;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class InvoiceController {

    private static final Logger logger = Logger.getLogger(InvoiceController.class.getName());

    @FXML private ComboBox<Repair> cmbRepair;
    @FXML private TextField txtServiceCharge;
    @FXML private TextField txtAmountPaid;
    @FXML private RadioButton rbCash;
    @FXML private RadioButton rbCard;
    @FXML private Label lblPartsTotal;
    @FXML private Label lblServiceCharge;
    @FXML private Label lblGrandTotal;
    @FXML private Label lblChange;
    @FXML private Label lblMessage;

    private final RepairDAO repairDAO = new RepairDAO();
    private final InvoiceDAO invoiceDAO = new InvoiceDAO();

    @FXML
    public void initialize() {
        cmbRepair.setItems(FXCollections.observableArrayList(repairDAO.findAll()));
        cmbRepair.valueProperty().addListener((obs, old, val) -> {
            if (val != null) calculatePartsTotal(val.getRepairId());
        });
        txtServiceCharge.textProperty().addListener((obs, old, val) -> updateTotal());
    }

    private void calculatePartsTotal(String repairId) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            List<RepairPart> parts = s.createQuery("from RepairPart where repairId = :r", RepairPart.class)
                    .setParameter("r", repairId).list();
            BigDecimal total = parts.stream().map(RepairPart::getLineTotal).reduce(BigDecimal.ZERO, BigDecimal::add);
            lblPartsTotal.setText("Rs. " + total.setScale(2));
            updateTotal();
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error calculating parts total: {0}", e.getMessage());
        }
    }

    private void updateTotal() {
        try {
            BigDecimal partsTotal = new BigDecimal(lblPartsTotal.getText().replace("Rs. ", ""));
            BigDecimal service = txtServiceCharge.getText().isEmpty() ? BigDecimal.ZERO : new BigDecimal(txtServiceCharge.getText());
            BigDecimal grand = partsTotal.add(service);
            lblServiceCharge.setText("Rs. " + service.setScale(2));
            lblGrandTotal.setText("Rs. " + grand.setScale(2));
            BigDecimal paid = txtAmountPaid.getText().isEmpty() ? BigDecimal.ZERO : new BigDecimal(txtAmountPaid.getText());
            BigDecimal change = paid.subtract(grand);
            lblChange.setText("Rs. " + (change.signum() < 0 ? BigDecimal.ZERO : change).setScale(2));
        } catch (NumberFormatException e) { /* Ignore */ }
    }

    @FXML
    private void handleSaveInvoice() {
        Repair selected = cmbRepair.getValue();
        if (selected == null) {
            lblMessage.setText("Select a repair first!");
            lblMessage.setStyle("-fx-text-fill: red;");
            return;
        }
        try {
            Invoice inv = new Invoice();
            inv.setInvoiceId("INV-" + System.currentTimeMillis());
            inv.setRepairId(selected.getRepairId());
            BigDecimal service = new BigDecimal(txtServiceCharge.getText());
            BigDecimal parts = new BigDecimal(lblPartsTotal.getText().replace("Rs. ", ""));
            BigDecimal grand = service.add(parts);
            inv.setServiceCharge(service);
            inv.setPartsTotal(parts);
            inv.setGrandTotal(grand);
            BigDecimal paid = new BigDecimal(txtAmountPaid.getText());
            inv.setAmountPaid(paid);
            inv.setPaymentMethod(rbCash.isSelected() ? "CASH" : "CARD");
            inv.setChangeAmount(paid.subtract(grand));
            invoiceDAO.save(inv);
            lblMessage.setText("Invoice Saved Successfully!");
            lblMessage.setStyle("-fx-text-fill: green;");
            selected.setStatus("Collected");
            repairDAO.update(selected);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error saving invoice: {0}", e.getMessage());
            lblMessage.setText("Error: " + e.getMessage());
            lblMessage.setStyle("-fx-text-fill: red;");
        }
    }

    private void navigateTo(String fxmlPath, String title) {
        Stage stage = (Stage) cmbRepair.getScene().getWindow();
        NavigationUtil.navigateTo(fxmlPath, title, stage);
    }

    @FXML
    private void handleLogout() {
        try {
            Stage stage = (Stage) cmbRepair.getScene().getWindow();
            NavigationUtil.navigateTo("/view/Login.fxml", "Login", stage);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Logout error: {0}", e.getMessage());
        }
    }

    @FXML private void goToDashboard() { navigateTo("/view/Dashboard.fxml", "Dashboard"); }
    @FXML private void goToCustomers() { navigateTo("/view/Customer.fxml", "Customers"); }
    @FXML private void goToDeviceIntake() { navigateTo("/view/DeviceIntake.fxml", "Device Intake"); }
    @FXML private void goToRepairManagement() { navigateTo("/view/RepairManagement.fxml", "Repair Management"); }
    @FXML private void goToSpareParts() { navigateTo("/view/SpareParts.fxml", "Spare Parts"); }
    @FXML private void goToPartsAllocation() { navigateTo("/view/PartsAllocation.fxml", "Parts Allocation"); }
    @FXML private void goToInvoice() { /* මේකේ ඉන්න නිසා */ }
    @FXML private void goToRepairHistory() { navigateTo("/view/RepairHistory.fxml", "Repair History"); }
    @FXML private void goToReports() { navigateTo("/view/Reports.fxml", "Reports"); }
}