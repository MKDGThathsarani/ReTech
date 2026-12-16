package org.example.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import org.example.dao.InvoiceDAO;
import org.example.dao.RepairDAO;
import org.example.model.Invoice;
import org.example.model.Repair;
import org.example.model.RepairPart;
import org.example.util.HibernateUtil;
import org.example.util.NavigationUtil;
import org.hibernate.Session;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class InvoiceController {

    private static final Logger logger = Logger.getLogger(InvoiceController.class.getName());

    private static final String AMOUNT_ZERO = "Rs. 0.00";
    private static final String STYLE_RED = "-fx-text-fill: red;";
    private static final String STYLE_GREEN = "-fx-text-fill: green;";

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
        cmbRepair.setConverter(new StringConverter<Repair>() {
            @Override
            public String toString(Repair r) {
                if (r == null) return "";
                return r.getRepairId() + " - " + r.getBrand() + " " + r.getModel() + " (" + r.getCustomerId() + ")";
            }

            @Override
            public Repair fromString(String s) {
                return null;
            }
        });

        loadRepairs();

        cmbRepair.valueProperty().addListener((obs, old, val) -> {
            if (val != null) {
                calculatePartsTotal(val.getRepairId());
            }
        });

        txtServiceCharge.textProperty().addListener((obs, old, val) -> updateTotal());
        txtAmountPaid.textProperty().addListener((obs, old, val) -> updateTotal());

        txtServiceCharge.setText("0.00");
        txtAmountPaid.setText("0.00");

        logger.info("Invoice screen initialized");
    }

    private void loadRepairs() {
        List<Repair> repairs = repairDAO.findAll();
        cmbRepair.setItems(FXCollections.observableArrayList(repairs));
        logger.log(Level.INFO, "Repairs loaded: {0}", repairs.size());
    }

    private void calculatePartsTotal(String repairId) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            List<RepairPart> parts = s.createQuery(
                            "from RepairPart where repairId = :r", RepairPart.class)
                    .setParameter("r", repairId).list();

            BigDecimal total = parts.stream()
                    .map(RepairPart::getLineTotal)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            lblPartsTotal.setText("Rs. " + total.setScale(2, RoundingMode.HALF_UP));
            updateTotal();
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error calculating parts total: {0}", e.getMessage());
        }
    }

    private void updateTotal() {
        try {
            BigDecimal partsTotal = parseAmount(lblPartsTotal.getText());
            BigDecimal service = parseAmount(txtServiceCharge.getText());
            BigDecimal grand = partsTotal.add(service);

            lblServiceCharge.setText("Rs. " + service.setScale(2, RoundingMode.HALF_UP));
            lblGrandTotal.setText("Rs. " + grand.setScale(2, RoundingMode.HALF_UP));

            BigDecimal paid = parseAmount(txtAmountPaid.getText());
            BigDecimal change = paid.subtract(grand);
            lblChange.setText("Rs. " + (change.signum() < 0 ? BigDecimal.ZERO : change).setScale(2, RoundingMode.HALF_UP));

        } catch (Exception e) {
            // ignore invalid input
        }
    }

    private BigDecimal parseAmount(String text) {
        if (text == null || text.isBlank()) return BigDecimal.ZERO;
        try {
            return new BigDecimal(text.replace("Rs. ", "").trim());
        } catch (NumberFormatException e) {
            return BigDecimal.ZERO;
        }
    }

    @FXML
    private void handleSaveInvoice() {
        Repair selected = cmbRepair.getValue();
        if (selected == null) {
            lblMessage.setText("Select a repair first!");
            lblMessage.setStyle(STYLE_RED);
            return;
        }

        try {
            Invoice existing = invoiceDAO.findByRepair(selected.getRepairId());
            if (existing != null) {
                lblMessage.setText("Invoice already exists for this repair!");
                lblMessage.setStyle(STYLE_RED);
                return;
            }

            Invoice inv = new Invoice();
            inv.setInvoiceId("INV-" + System.currentTimeMillis());
            inv.setRepairId(selected.getRepairId());

            BigDecimal service = parseAmount(txtServiceCharge.getText());
            BigDecimal parts = parseAmount(lblPartsTotal.getText());
            BigDecimal grand = service.add(parts);

            inv.setServiceCharge(service);
            inv.setPartsTotal(parts);
            inv.setGrandTotal(grand);

            BigDecimal paid = parseAmount(txtAmountPaid.getText());

            if (rbCard.isSelected() && paid.compareTo(grand) != 0) {
                lblMessage.setText("Card payment must equal the grand total!");
                lblMessage.setStyle(STYLE_RED);
                return;
            }

            if (rbCash.isSelected() && paid.compareTo(grand) < 0) {
                lblMessage.setText("Amount paid is less than the grand total!");
                lblMessage.setStyle(STYLE_RED);
                return;
            }

            inv.setAmountPaid(paid);
            inv.setPaymentMethod(rbCash.isSelected() ? "CASH" : "CARD");
            inv.setChangeAmount(paid.subtract(grand));

            invoiceDAO.save(inv);

            selected.setStatus("Collected");
            repairDAO.update(selected);

            lblMessage.setText("Invoice Saved Successfully! Total: Rs. " + grand.setScale(2, RoundingMode.HALF_UP));
            lblMessage.setStyle(STYLE_GREEN);

            loadRepairs();
            cmbRepair.getSelectionModel().clearSelection();

            txtServiceCharge.setText("0.00");
            txtAmountPaid.setText("0.00");
            lblPartsTotal.setText(AMOUNT_ZERO);
            lblServiceCharge.setText(AMOUNT_ZERO);
            lblGrandTotal.setText(AMOUNT_ZERO);
            lblChange.setText(AMOUNT_ZERO);

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error saving invoice: {0}", e.getMessage());
            lblMessage.setText("Error: " + e.getMessage());
            lblMessage.setStyle(STYLE_RED);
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