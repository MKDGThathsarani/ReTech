package org.example.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;
import java.util.logging.Logger;

public class DashboardController {

    private static final Logger logger = Logger.getLogger(DashboardController.class.getName());

    @FXML private TableView<?> tblRepairs;
    @FXML private TableColumn<?, ?> colId;
    @FXML private TableColumn<?, ?> colCustomer;
    @FXML private TableColumn<?, ?> colDevice;
    @FXML private TableColumn<?, ?> colStatus;
    @FXML private PieChart pieChart;

    @FXML
    public void initialize() {
        logger.info("Dashboard Loaded Successfully!");
    }

    // එකම Window එකේ Scene එක මාරු කරන method එක
    private void switchScene(String fxmlPath, String title) {
        try {
            Stage stage = (Stage) tblRepairs.getScene().getWindow();
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            stage.setTitle("ReTech - " + title);
            stage.setScene(new Scene(root));
        } catch (Exception e) {
            logger.severe("Error loading scene: " + e.getMessage());
        }
    }

    @FXML
    private void goToCustomers() { switchScene("/view/Customer.fxml", "Customers"); }

    @FXML
    private void goToRepairManagement() { switchScene("/view/RepairManagement.fxml", "Repair Management"); }

    @FXML
    private void goToPartsAllocation() { switchScene("/view/PartsAllocation.fxml", "Parts Allocation"); }

    @FXML
    private void goToRepairHistory() { switchScene("/view/RepairHistory.fxml", "Repair History"); }

    @FXML
    private void goToDeviceIntake() { switchScene("/view/DeviceIntake.fxml", "Device Intake"); }

    @FXML
    private void goToSpareParts() { switchScene("/view/SpareParts.fxml", "Spare Parts"); }

    @FXML
    private void goToInvoice() { switchScene("/view/Invoice.fxml", "Invoice & Payment"); }

    @FXML
    private void goToReports() { switchScene("/view/Reports.fxml", "Reports"); }

    @FXML
    private void handleLogout() {
        try {
            Stage stage = (Stage) tblRepairs.getScene().getWindow();
            Parent root = FXMLLoader.load(getClass().getResource("/view/Login.fxml"));
            stage.setTitle("ReTech - Login");
            stage.setScene(new Scene(root));
        } catch (Exception e) {
            logger.severe("Logout error: " + e.getMessage());
        }
    }

    @FXML
    private void goToDashboard() {
        // දැනට ඉන්න නිසා මොකුත් කරන්න ඕන නෑ
    }
}