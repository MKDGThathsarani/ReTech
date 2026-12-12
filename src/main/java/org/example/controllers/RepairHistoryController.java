package org.example.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.dao.InvoiceDAO;
import org.example.dao.RepairDAO;
import org.example.model.Invoice;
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
        // Initialize columns
        colRepairId.setCellValueFactory(new PropertyValueFactory<>("repairId"));
        colCustomer.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        colDevice.setCellValueFactory(new PropertyValueFactory<>("deviceType"));
        colCompleted.setCellValueFactory(new PropertyValueFactory<>("receivedDate")); // Placeholder
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        // colAmount එකට අපි පස්සේ Invoice එකෙන් ගේමු (දැනට හිස්ව)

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
        // Filter logic (මේක පස්සේ අපි හදමු)
        tblHistory.setItems(FXCollections.observableArrayList(repairs));
    }
}