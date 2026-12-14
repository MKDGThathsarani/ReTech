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
        } catch (Exception e) { e.printStackTrace(); }
    }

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
        } catch (Exception e) { e.printStackTrace(); }
    }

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
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    private void goToRepairHistory() {
        try {
            javafx.stage.Stage stage = (javafx.stage.Stage) tblRepairs.getScene().getWindow();
            stage.close();
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/view/RepairHistory.fxml"));
            javafx.scene.Parent root = loader.load();
            javafx.stage.Stage historyStage = new javafx.stage.Stage();
            historyStage.setTitle("ReTech - Repair History");
            historyStage.setScene(new javafx.scene.Scene(root));
            historyStage.show();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    private void goToDeviceIntake() {
        try {
            javafx.stage.Stage stage = (javafx.stage.Stage) tblRepairs.getScene().getWindow();
            stage.close();
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/view/DeviceIntake.fxml"));
            javafx.scene.Parent root = loader.load();
            javafx.stage.Stage newStage = new javafx.stage.Stage();
            newStage.setTitle("ReTech - Device Intake");
            newStage.setScene(new javafx.scene.Scene(root));
            newStage.show();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    private void goToSpareParts() {
        try {
            javafx.stage.Stage stage = (javafx.stage.Stage) tblRepairs.getScene().getWindow();
            stage.close();
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/view/SpareParts.fxml"));
            javafx.scene.Parent root = loader.load();
            javafx.stage.Stage newStage = new javafx.stage.Stage();
            newStage.setTitle("ReTech - Spare Parts");
            newStage.setScene(new javafx.scene.Scene(root));
            newStage.show();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    private void goToInvoice() {
        try {
            javafx.stage.Stage stage = (javafx.stage.Stage) tblRepairs.getScene().getWindow();
            stage.close();
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/view/Invoice.fxml"));
            javafx.scene.Parent root = loader.load();
            javafx.stage.Stage newStage = new javafx.stage.Stage();
            newStage.setTitle("ReTech - Invoice & Payment");
            newStage.setScene(new javafx.scene.Scene(root));
            newStage.show();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    private void goToReports() {
        try {
            javafx.stage.Stage stage = (javafx.stage.Stage) tblRepairs.getScene().getWindow();
            stage.close();
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/view/Reports.fxml"));
            javafx.scene.Parent root = loader.load();
            javafx.stage.Stage newStage = new javafx.stage.Stage();
            newStage.setTitle("ReTech - Reports");
            newStage.setScene(new javafx.scene.Scene(root));
            newStage.show();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    private void handleLogout() {
        try {
            javafx.stage.Stage stage = (javafx.stage.Stage) tblRepairs.getScene().getWindow();
            stage.close();
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/view/Login.fxml"));
            javafx.scene.Parent root = loader.load();
            javafx.stage.Stage newStage = new javafx.stage.Stage();
            newStage.setTitle("ReTech - Login");
            newStage.setScene(new javafx.scene.Scene(root));
            newStage.show();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    private void goToDashboard() {
        // දැනට ඉන්න නිසා මොකුත් කරන්න ඕන නෑ
    }
}