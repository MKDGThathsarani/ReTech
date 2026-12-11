package org.example.controllers;

import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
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

    // Customer Management එකට යන්න
    @FXML
    private void goToCustomers() {
        try {
            javafx.stage.Stage stage = (javafx.stage.Stage) tblRepairs.getScene().getWindow();
            stage.close();

            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/view/Customer.fxml"));
            javafx.scene.Parent root = loader.load();

            javafx.stage.Stage customerStage = new javafx.stage.Stage();
            customerStage.setTitle("ReTech - Customer Management");
            customerStage.setScene(new javafx.scene.Scene(root));
            customerStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Repair Management එකට යන්න
    @FXML
    private void goToRepairManagement() {
        try {
            javafx.stage.Stage stage = (javafx.stage.Stage) tblRepairs.getScene().getWindow();
            stage.close();

            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/view/RepairManagement.fxml"));
            javafx.scene.Parent root = loader.load();

            javafx.stage.Stage repairStage = new javafx.stage.Stage();
            repairStage.setTitle("ReTech - Repair Management");
            repairStage.setScene(new javafx.scene.Scene(root));
            repairStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Parts Allocation එකට යන්න (මේකයි අලුතෙන් දාන්නේ)
    @FXML
    private void goToPartsAllocation() {
        try {
            javafx.stage.Stage stage = (javafx.stage.Stage) tblRepairs.getScene().getWindow();
            stage.close();

            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/view/PartsAllocation.fxml"));
            javafx.scene.Parent root = loader.load();

            javafx.stage.Stage allocationStage = new javafx.stage.Stage();
            allocationStage.setTitle("ReTech - Parts Allocation");
            allocationStage.setScene(new javafx.scene.Scene(root));
            allocationStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}