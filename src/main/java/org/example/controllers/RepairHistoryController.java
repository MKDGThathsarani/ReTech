package org.example.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.dao.InvoiceDAO;
import org.example.dao.RepairDAO;
import org.example.model.Repair;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class RepairHistoryController {

    @FXML private DatePicker dpFrom, dpTo;
    @FXML private ComboBox<String> cmbStatus;
    @FXML private TableView<Repair> tblHistory;
    @FXML private TableColumn<Repair, String> colRepairId, colCustomer, colDevice, colCompleted, colStatus;
    @FXML private TableColumn<Repair, BigDecimal> colAmount;

    private final RepairDAO repairDAO = new RepairDAO();
    private final InvoiceDAO invoiceDAO = new InvoiceDAO();

    @FXML
    public void initialize() {
        colRepairId.setCellValueFactory(new PropertyValueFactory<>("repairId"));
        colCustomer.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        colDevice.setCellValueFactory(new PropertyValueFactory<>("deviceType"));
        colCompleted.setCellValueFactory(new PropertyValueFactory<>("receivedDate"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        cmbStatus.setItems(FXCollections.observableArrayList("All", "Collected", "Cancelled"));
        cmbStatus.setValue("Collected");

        dpFrom.setValue(LocalDate.now().minusMonths(1));
        dpTo.setValue(LocalDate.now());

        loadData();
    }

    @FXML
    private void handleSearch() {
        loadData();
    }

    private void loadData() {
        List<Repair> repairs = repairDAO.findAll();
        tblHistory.setItems(FXCollections.observableArrayList(repairs));
    }

    // ⬇️ මේකයි Dashboard එකට යන්න
    @FXML
    private void goToDashboard() {
        try {
            javafx.stage.Stage stage = (javafx.stage.Stage) tblHistory.getScene().getWindow();
            stage.close();
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/view/Dashboard.fxml"));
            javafx.scene.Parent root = loader.load();
            javafx.stage.Stage dashboardStage = new javafx.stage.Stage();
            dashboardStage.setTitle("ReTech - Dashboard");
            dashboardStage.setScene(new javafx.scene.Scene(root));
            dashboardStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}