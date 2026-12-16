package org.example.controllers;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.dao.RepairDAO;
import org.example.dao.SparePartDAO;
import org.example.model.Repair;
import org.example.model.RepairPart;
import org.example.model.SparePart;
import org.example.service.PartsAllocationService;
import org.example.util.NavigationUtil;

import java.math.BigDecimal;
import java.util.logging.Logger;

public class PartsAllocationController {

    private static final Logger logger = Logger.getLogger(PartsAllocationController.class.getName());
    private static final String TITLE_ERROR = "Error";
    private static final String TITLE_SUCCESS = "Success";

    @FXML private ComboBox<Repair> cmbRepair;
    @FXML private ComboBox<SparePart> cmbPart;
    @FXML private TextField txtQty;
    @FXML private Label lblTotalCost;
    @FXML private TableView<RepairPart> tblAllocations;

    @FXML private TableColumn<RepairPart, String> colPart;
    @FXML private TableColumn<RepairPart, Integer> colQty;
    @FXML private TableColumn<RepairPart, BigDecimal> colPrice;
    @FXML private TableColumn<RepairPart, BigDecimal> colLineTotal;
    @FXML private TableColumn<RepairPart, Void> colAction;

    private final RepairDAO repairDAO = new RepairDAO();
    private final SparePartDAO partDAO = new SparePartDAO();
    private final PartsAllocationService allocationService = new PartsAllocationService();

    private final ObservableList<RepairPart> currentAllocations = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        tblAllocations.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        cmbRepair.setItems(FXCollections.observableArrayList(repairDAO.findAll()));
        cmbPart.setItems(FXCollections.observableArrayList(partDAO.findAll()));

        colPart.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPartId()));
        colQty.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getQty()).asObject());
        colPrice.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getUnitPriceAtAlloc()));
        colLineTotal.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getLineTotal()));

        colAction.setCellFactory(col -> new TableCell<>() {
            final Button btn = new Button("Remove");
            {
                btn.setStyle("-fx-background-color: #E53935; -fx-text-fill: white; -fx-background-radius: 4;");
                btn.setOnAction(e -> { currentAllocations.remove(getTableRow().getItem()); updateTotal(); });
            }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btn);
            }
        });

        tblAllocations.setItems(currentAllocations);
    }

    @FXML
    private void handleAddPart() {
        SparePart part = cmbPart.getValue();
        if (part == null) { showAlert(TITLE_ERROR, "Select a part first!"); return; }
        try {
            int qty = Integer.parseInt(txtQty.getText());
            if (qty <= 0) throw new NumberFormatException();
            RepairPart rp = new RepairPart(null, part.getPartId(), qty, part.getUnitPrice());
            currentAllocations.add(rp);
            updateTotal();
        } catch (NumberFormatException e) { showAlert(TITLE_ERROR, "Enter a valid quantity!"); }
    }

    private void updateTotal() {
        BigDecimal total = currentAllocations.stream().map(RepairPart::getLineTotal).reduce(BigDecimal.ZERO, BigDecimal::add);
        lblTotalCost.setText("Rs. " + total.setScale(2));
    }

    @FXML
    private void handleConfirm() {
        Repair selectedRepair = cmbRepair.getValue();
        if (selectedRepair == null) { showAlert(TITLE_ERROR, "Select a repair job first!"); return; }
        if (currentAllocations.isEmpty()) { showAlert(TITLE_ERROR, "No parts allocated!"); return; }
        try {
            for (RepairPart rp : currentAllocations) rp.setRepairId(selectedRepair.getRepairId());
            allocationService.confirmAllocation(currentAllocations);
            showAlert(TITLE_SUCCESS, "Parts allocated successfully!");
            handleClear();
        } catch (Exception e) {
            logger.severe("Allocation error: " + e.getMessage());
            showAlert(TITLE_ERROR, e.getMessage());
        }
    }

    @FXML
    private void handleClear() {
        currentAllocations.clear();
        cmbRepair.getSelectionModel().clearSelection();
        cmbPart.getSelectionModel().clearSelection();
        txtQty.setText("1");
        updateTotal();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void navigateTo(String fxmlPath, String title) {
        Stage stage = (Stage) tblAllocations.getScene().getWindow();
        NavigationUtil.navigateTo(fxmlPath, title, stage);
    }

    @FXML
    private void handleLogout() {
        try {
            Stage stage = (Stage) tblAllocations.getScene().getWindow();
            NavigationUtil.navigateTo("/view/Login.fxml", "Login", stage);
        } catch (Exception e) {
            logger.severe("Logout error: " + e.getMessage());
        }
    }

    @FXML private void goToDashboard() { navigateTo("/view/Dashboard.fxml", "Dashboard"); }
    @FXML private void goToCustomers() { navigateTo("/view/Customer.fxml", "Customers"); }
    @FXML private void goToDeviceIntake() { navigateTo("/view/DeviceIntake.fxml", "Device Intake"); }
    @FXML private void goToRepairManagement() { navigateTo("/view/RepairManagement.fxml", "Repair Management"); }
    @FXML private void goToSpareParts() { navigateTo("/view/SpareParts.fxml", "Spare Parts"); }
    @FXML private void goToPartsAllocation() { /* මේකේ ඉන්න නිසා */ }
    @FXML private void goToInvoice() { navigateTo("/view/Invoice.fxml", "Invoice & Payment"); }
    @FXML private void goToRepairHistory() { navigateTo("/view/RepairHistory.fxml", "Repair History"); }
    @FXML private void goToReports() { navigateTo("/view/Reports.fxml", "Reports"); }
}