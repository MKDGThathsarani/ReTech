package org.example.controllers;

import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import java.util.logging.Logger;

public class DashboardController {

    private static final Logger logger = Logger.getLogger(DashboardController.class.getName());

    // FXML එකේ තියෙන fx:id වලට හරියටම ගැලපෙන variables (තියෙන්නම ඕනේ)
    @FXML private TableView<?> tblRepairs;
    @FXML private TableColumn<?, ?> colId;
    @FXML private TableColumn<?, ?> colCustomer;
    @FXML private TableColumn<?, ?> colDevice;
    @FXML private TableColumn<?, ?> colStatus;
    @FXML private PieChart pieChart;

    @FXML
    public void initialize() {
        // මේක Dashboard එක load වෙද්දී auto run වෙනවා
        logger.info("Dashboard Loaded Successfully!");

        // පසුව මෙතන අපි Database එකෙන් data අරගෙන table එකට සහ pie chart එකට දාමු.
    }
}