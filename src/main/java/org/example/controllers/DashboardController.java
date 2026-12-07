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
            // 1. දැනට තියෙන Dashboard window එක වහන්න
            javafx.stage.Stage stage = (javafx.stage.Stage) tblRepairs.getScene().getWindow();
            stage.close();

            // 2. Customer Management FXML එක load කරන්න
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/view/Customer.fxml"));
            javafx.scene.Parent root = loader.load();

            // 3. අලුත් window එකක ඒක පෙන්නන්න
            javafx.stage.Stage customerStage = new javafx.stage.Stage();
            customerStage.setTitle("ReTech - Customer Management");
            customerStage.setScene(new javafx.scene.Scene(root));
            customerStage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}