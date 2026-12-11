package org.example.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.dao.InvoiceDAO;
import org.example.dao.RepairDAO;
import org.example.model.Invoice;
import org.example.model.Repair;
import org.example.model.RepairPart;
import org.example.util.HibernateUtil;
import org.hibernate.Session;

import java.math.BigDecimal;
import java.util.List;

public class InvoiceController {

    @FXML private ComboBox<Repair> cmbRepair;
    @FXML private TextField txtServiceCharge, txtAmountPaid;
    @FXML private RadioButton rbCash, rbCard;
    @FXML private Label lblPartsTotal, lblServiceCharge, lblGrandTotal, lblChange, lblMessage;

    private final RepairDAO repairDAO = new RepairDAO();
    private final InvoiceDAO invoiceDAO = new InvoiceDAO();

    @FXML
    public void initialize() {
        cmbRepair.setItems(FXCollections.observableArrayList(repairDAO.findAll()));

        // Repair එකක් තෝරාගත්තම ඒකේ තියෙන Parts වල මිල ගණන් හදමු
        cmbRepair.valueProperty().addListener((obs, old, val) -> {
            if (val != null) {
                calculatePartsTotal(val.getRepairId());
            }
        });

        // Service charge එක වෙනස් වෙද්දී Grand Total එක update කරමු
        txtServiceCharge.textProperty().addListener((obs, old, val) -> updateTotal());
    }

    private void calculatePartsTotal(String repairId) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            List<RepairPart> parts = s.createQuery("from RepairPart where repairId = :r", RepairPart.class)
                    .setParameter("r", repairId).list();

            BigDecimal total = parts.stream()
                    .map(RepairPart::getLineTotal)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            lblPartsTotal.setText("Rs. " + total.setScale(2));
            updateTotal();
        }
    }

    private void updateTotal() {
        try {
            BigDecimal partsTotal = new BigDecimal(lblPartsTotal.getText().replace("Rs. ", ""));
            BigDecimal service = txtServiceCharge.getText().isEmpty() ? BigDecimal.ZERO : new BigDecimal(txtServiceCharge.getText());
            BigDecimal grand = partsTotal.add(service);

            lblServiceCharge.setText("Rs. " + service.setScale(2));
            lblGrandTotal.setText("Rs. " + grand.setScale(2));

            // Change එක හදමු
            BigDecimal paid = txtAmountPaid.getText().isEmpty() ? BigDecimal.ZERO : new BigDecimal(txtAmountPaid.getText());
            BigDecimal change = paid.subtract(grand);
            lblChange.setText("Rs. " + (change.signum() < 0 ? BigDecimal.ZERO : change).setScale(2));

        } catch (NumberFormatException e) {
            // Ignore invalid inputs
        }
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
            String invId = "INV-" + System.currentTimeMillis(); // Simple ID
            inv.setInvoiceId(invId);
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

            // Update Repair Status to "Collected"
            selected.setStatus("Collected");
            repairDAO.update(selected);

        } catch (Exception e) {
            lblMessage.setText("Error: " + e.getMessage());
            lblMessage.setStyle("-fx-text-fill: red;");
        }
    }
}