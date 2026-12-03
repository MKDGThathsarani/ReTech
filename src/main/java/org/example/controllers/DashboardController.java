package org.example.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import java.net.URL;
import java.util.ResourceBundle;

public class DashboardController implements Initializable {
    @FXML private TableView<RepairTM> tblRepairs;
    @FXML private TableColumn<RepairTM, String> colId;
    @FXML private TableColumn<RepairTM, String> colCustomer;
    @FXML private TableColumn<RepairTM, String> colDevice;
    @FXML private TableColumn<RepairTM, String> colStatus;
    @FXML private PieChart pieChart;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colId.setCellValueFactory(new PropertyValueFactory<>("repairId"));
        colCustomer.setCellValueFactory(new PropertyValueFactory<>("customer"));
        colDevice.setCellValueFactory(new PropertyValueFactory<>("device"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        // Status eka pill wage penna
        colStatus.setCellFactory(col -> new TableCell<>() {
            @Override protected void updateItem(String s, boolean empty) {
                super.updateItem(s, empty);
                if (empty || s == null) { setGraphic(null); setText(null); return; }
                Label pill = new Label(s);
                pill.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 11px; -fx-padding: 4 12; -fx-background-radius: 12;");
                String bg = switch (s) {
                    case "In Progress" -> "#1478C8";
                    case "Pending" -> "#E6A200";
                    case "Ready" -> "#E86A00";
                    default -> "#2E9E5B";
                };
                pill.setStyle(pill.getStyle() + "-fx-background-color: " + bg + ";");
                setGraphic(pill); setText(null);
            }
        });

        tblRepairs.setItems(FXCollections.observableArrayList(
                new RepairTM("R-1024", "Ahmed Khan", "iPhone 13 Pro", "In Progress"),
                new RepairTM("R-1023", "Sara Ali", "Samsung S22", "Pending"),
                new RepairTM("R-1022", "Bilal Hussain", "MacBook Air M1", "Ready"),
                new RepairTM("R-1021", "Fatima Noor", "Dell Inspiron", "Completed")
        ));

        ObservableList<PieChart.Data> pieData = FXCollections.observableArrayList(
                new PieChart.Data("Completed", 40),
                new PieChart.Data("In Progress", 35),
                new PieChart.Data("Ready", 15),
                new PieChart.Data("Pending", 10)
        );
        pieChart.setData(pieData);
        pieChart.setLabelsVisible(false);
        // Chart colours design eke wage
        String[] colors = {"#2E9E5B", "#1478C8", "#E86A00", "#E6A200"};
        for (int i = 0; i < pieData.size(); i++) {
            pieData.get(i).getNode().setStyle("-fx-pie-color: " + colors[i] + ";");
        }
    }

    public static class RepairTM {
        private String repairId, customer, device, status;
        public RepairTM(String r, String c, String d, String s){ repairId=r; customer=c; device=d; status=s; }
        public String getRepairId(){ return repairId; }
        public String getCustomer(){ return customer; }
        public String getDevice(){ return device; }
        public String getStatus(){ return status; }
    }
}