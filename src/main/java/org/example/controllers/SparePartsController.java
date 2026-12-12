package org.example.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.dao.SparePartDAO;
import org.example.model.SparePart;
import org.example.util.NavigationUtil;

import java.math.BigDecimal;
import java.util.List;

public class SparePartsController {

    @FXML private TextField txtPartId, txtName, txtCompatible, txtUnitPrice, txtStockQty, txtReorderLevel;
    @FXML private ComboBox<String> cmbCategory;
    @FXML private TableView<SparePart> tblParts;
    @FXML private TableColumn<SparePart, String> colPartId, colName, colCategory, colCompatible;
    @FXML private TableColumn<SparePart, BigDecimal> colPrice;
    @FXML private TableColumn<SparePart, Integer> colStock, colReorder;
    @FXML private Label lblTotal;

    private final SparePartDAO dao = new SparePartDAO();

    @FXML
    public void initialize() {
        colPartId.setCellValueFactory(new PropertyValueFactory<>("partId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colCompatible.setCellValueFactory(new PropertyValueFactory<>("compatibleDevice"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stockQty"));
        colReorder.setCellValueFactory(new PropertyValueFactory<>("reorderLevel"));

        cmbCategory.setItems(FXCollections.observableArrayList("Battery", "Screen", "Connector", "Camera", "Other"));

        tblParts.getSelectionModel().selectedItemProperty().addListener((obs, old, sel) -> {
            if (sel != null) {
                txtPartId.setText(sel.getPartId());
                txtName.setText(sel.getName());
                cmbCategory.setValue(sel.getCategory());
                txtCompatible.setText(sel.getCompatibleDevice());
                txtUnitPrice.setText(sel.getUnitPrice().toString());
                txtStockQty.setText(String.valueOf(sel.getStockQty()));
                txtReorderLevel.setText(String.valueOf(sel.getReorderLevel()));
            }
        });

        generateId();
        loadTable();
    }

    private void generateId() {
        int count = dao.findAll().size();
        txtPartId.setText("SP" + String.format("%03d", count + 1));
        txtPartId.setEditable(false);
    }

    private void loadTable() {
        List<SparePart> parts = dao.findAll();
        tblParts.setItems(FXCollections.observableArrayList(parts));
        lblTotal.setText("Total Records: " + parts.size());
    }

    @FXML
    private void handleAdd() {
        try {
            SparePart p = new SparePart(txtPartId.getText(), txtName.getText(), cmbCategory.getValue(),
                    txtCompatible.getText(), new BigDecimal(txtUnitPrice.getText()),
                    Integer.parseInt(txtStockQty.getText()), Integer.parseInt(txtReorderLevel.getText()));
            dao.save(p);
            loadTable();
            handleClear();
            showAlert("Success", "Part Added!");
        } catch (Exception e) { showAlert("Error", "Invalid input: " + e.getMessage()); }
    }

    @FXML
    private void handleUpdate() {
        SparePart selected = tblParts.getSelectionModel().getSelectedItem();
        if (selected == null) { showAlert("Error", "Select a part first!"); return; }
        try {
            selected.setName(txtName.getText());
            selected.setCategory(cmbCategory.getValue());
            selected.setCompatibleDevice(txtCompatible.getText());
            selected.setUnitPrice(new BigDecimal(txtUnitPrice.getText()));
            selected.setStockQty(Integer.parseInt(txtStockQty.getText()));
            selected.setReorderLevel(Integer.parseInt(txtReorderLevel.getText()));
            dao.update(selected);
            loadTable();
            showAlert("Success", "Part Updated!");
        } catch (Exception e) { showAlert("Error", "Invalid input: " + e.getMessage()); }
    }

    @FXML
    private void handleDelete() {
        SparePart selected = tblParts.getSelectionModel().getSelectedItem();
        if (selected == null) { showAlert("Error", "Select a part first!"); return; }
        dao.delete(selected.getPartId());
        loadTable();
        handleClear();
        showAlert("Success", "Part Deleted!");
    }

    @FXML
    private void handleRestock() {
        SparePart selected = tblParts.getSelectionModel().getSelectedItem();
        if (selected == null) { showAlert("Error", "Select a part first!"); return; }
        TextInputDialog dialog = new TextInputDialog("10");
        dialog.setTitle("Restock");
        dialog.setHeaderText("Restock " + selected.getName());
        dialog.setContentText("Enter quantity to add:");
        dialog.showAndWait().ifPresent(qty -> {
            try {
                int add = Integer.parseInt(qty);
                selected.setStockQty(selected.getStockQty() + add);
                dao.update(selected);
                loadTable();
                showAlert("Success", "Restocked " + add + " items!");
            } catch (NumberFormatException e) { showAlert("Error", "Invalid quantity!"); }
        });
    }

    @FXML
    private void handleClear() {
        txtName.clear(); txtCompatible.clear(); txtUnitPrice.clear(); txtStockQty.clear(); txtReorderLevel.clear();
        cmbCategory.getSelectionModel().clearSelection();
        tblParts.getSelectionModel().clearSelection();
        generateId();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // Navigation Methods
    private void navigateTo(String fxmlPath, String title) {
        Stage stage = (Stage) tblParts.getScene().getWindow();
        NavigationUtil.navigateTo(fxmlPath, title, stage);
    }

    @FXML
    private void handleLogout() {
        try {
            Stage stage = (Stage) tblParts.getScene().getWindow();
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
    @FXML private void goToRepairManagement() { navigateTo("/view/RepairManagement.fxml", "Repair Management"); }
    @FXML private void goToSpareParts() { /* මේකේ ඉන්න නිසා මොකුත් නෑ */ }
    @FXML private void goToPartsAllocation() { navigateTo("/view/PartsAllocation.fxml", "Parts Allocation"); }
    @FXML private void goToInvoice() { navigateTo("/view/Invoice.fxml", "Invoice & Payment"); }
    @FXML private void goToRepairHistory() { navigateTo("/view/RepairHistory.fxml", "Repair History"); }
    @FXML private void goToReports() { navigateTo("/view/Reports.fxml", "Reports"); }
}