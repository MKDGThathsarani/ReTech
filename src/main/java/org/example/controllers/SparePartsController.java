package org.example.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.dao.SparePartDAO;
import org.example.model.SparePart;
import org.example.util.NavigationUtil;

import java.math.BigDecimal;
import java.util.List;
import java.util.logging.Logger;

public class SparePartsController {

    private static final Logger logger = Logger.getLogger(SparePartsController.class.getName());
    private static final String TITLE_SUCCESS = "Success";
    private static final String TITLE_ERROR = "Error";
    private static final String MSG_SELECT_PART = "Select a part first!";

    @FXML private TextField txtPartId;
    @FXML private TextField txtName;
    @FXML private TextField txtCompatible;
    @FXML private TextField txtUnitPrice;
    @FXML private TextField txtStockQty;
    @FXML private TextField txtReorderLevel;

    @FXML private ComboBox<String> cmbCategory;

    @FXML private TableView<SparePart> tblParts;

    @FXML private TableColumn<SparePart, String> colPartId;
    @FXML private TableColumn<SparePart, String> colName;
    @FXML private TableColumn<SparePart, String> colCategory;
    @FXML private TableColumn<SparePart, String> colCompatible;

    @FXML private TableColumn<SparePart, BigDecimal> colPrice;

    @FXML private TableColumn<SparePart, Integer> colStock;
    @FXML private TableColumn<SparePart, Integer> colReorder;

    @FXML private Label lblTotal;

    private final SparePartDAO dao = new SparePartDAO();

    @FXML
    public void initialize() {
        tblParts.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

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
            showAlert(TITLE_SUCCESS, "Part Added!");
        } catch (Exception e) {
            logger.severe("Error adding part: " + e.getMessage());
            showAlert(TITLE_ERROR, "Invalid input: " + e.getMessage());
        }
    }

    @FXML
    private void handleUpdate() {
        SparePart selected = tblParts.getSelectionModel().getSelectedItem();
        if (selected == null) { showAlert(TITLE_ERROR, MSG_SELECT_PART); return; }
        try {
            selected.setName(txtName.getText());
            selected.setCategory(cmbCategory.getValue());
            selected.setCompatibleDevice(txtCompatible.getText());
            selected.setUnitPrice(new BigDecimal(txtUnitPrice.getText()));
            selected.setStockQty(Integer.parseInt(txtStockQty.getText()));
            selected.setReorderLevel(Integer.parseInt(txtReorderLevel.getText()));
            dao.update(selected);
            loadTable();
            showAlert(TITLE_SUCCESS, "Part Updated!");
        } catch (Exception e) {
            logger.severe("Error updating part: " + e.getMessage());
            showAlert(TITLE_ERROR, "Invalid input: " + e.getMessage());
        }
    }

    @FXML
    private void handleDelete() {
        SparePart selected = tblParts.getSelectionModel().getSelectedItem();
        if (selected == null) { showAlert(TITLE_ERROR, MSG_SELECT_PART); return; }
        dao.delete(selected.getPartId());
        loadTable();
        handleClear();
        showAlert(TITLE_SUCCESS, "Part Deleted!");
    }

    @FXML
    private void handleRestock() {
        SparePart selected = tblParts.getSelectionModel().getSelectedItem();
        if (selected == null) { showAlert(TITLE_ERROR, MSG_SELECT_PART); return; }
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
                showAlert(TITLE_SUCCESS, "Restocked " + add + " items!");
            } catch (NumberFormatException e) {
                logger.severe("Invalid quantity: " + e.getMessage());
                showAlert(TITLE_ERROR, "Invalid quantity!");
            }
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

    private void navigateTo(String fxmlPath, String title) {
        Stage stage = (Stage) tblParts.getScene().getWindow();
        NavigationUtil.navigateTo(fxmlPath, title, stage);
    }

    @FXML
    private void handleLogout() {
        try {
            Stage stage = (Stage) tblParts.getScene().getWindow();
            NavigationUtil.navigateTo("/view/Login.fxml", "Login", stage);
        } catch (Exception e) {
            logger.severe("Logout error: " + e.getMessage());
        }
    }

    @FXML private void goToDashboard() { navigateTo("/view/Dashboard.fxml", "Dashboard"); }
    @FXML private void goToCustomers() { navigateTo("/view/Customer.fxml", "Customers"); }
    @FXML private void goToDeviceIntake() { navigateTo("/view/DeviceIntake.fxml", "Device Intake"); }
    @FXML private void goToRepairManagement() { navigateTo("/view/RepairManagement.fxml", "Repair Management"); }
    @FXML private void goToSpareParts() { /* මේකේ ඉන්න නිසා */ }
    @FXML private void goToPartsAllocation() { navigateTo("/view/PartsAllocation.fxml", "Parts Allocation"); }
    @FXML private void goToInvoice() { navigateTo("/view/Invoice.fxml", "Invoice & Payment"); }
    @FXML private void goToRepairHistory() { navigateTo("/view/RepairHistory.fxml", "Repair History"); }
    @FXML private void goToReports() { navigateTo("/view/Reports.fxml", "Reports"); }
}