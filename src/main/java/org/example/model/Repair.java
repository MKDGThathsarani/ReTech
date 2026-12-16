package org.example.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "repairs")
public class Repair {

    @Id
    @Column(name = "repair_id", length = 20)
    private String repairId;

    @Column(name = "customer_id", nullable = false, length = 20)
    private String customerId;

    @Column(name = "device_type", length = 50)
    private String deviceType;

    @Column(length = 50)
    private String brand;

    @Column(length = 50)
    private String model;

    @Column(name = "serial_no", length = 50)
    private String serialNo;

    @Column(columnDefinition = "TEXT")
    private String fault;

    @Column(name = "received_date")
    private LocalDate receivedDate;

    @Column(name = "est_completion_date")
    private LocalDate estCompletionDate;

    @Column(length = 50)
    private String technician;

    @Column(name = "est_charge", precision = 10, scale = 2)
    private BigDecimal estCharge;

    @Column(columnDefinition = "TEXT")
    private String diagnosis;

    @Column(name = "final_charge", precision = 10, scale = 2)
    private BigDecimal finalCharge;

    @Column(nullable = false, length = 30)
    private String status = "Received";

    @Column(columnDefinition = "TEXT")
    private String notes;

    public Repair() {
        // JPA requires a no-argument constructor
    }

    @Override
    public String toString() {
        return repairId + " - " + brand + " " + model + " (" + customerId + ")";
    }

    // Getters / setters
    public String getRepairId() { return repairId; }
    public void setRepairId(String repairId) { this.repairId = repairId; }
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public String getDeviceType() { return deviceType; }
    public void setDeviceType(String deviceType) { this.deviceType = deviceType; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getSerialNo() { return serialNo; }
    public void setSerialNo(String serialNo) { this.serialNo = serialNo; }
    public String getFault() { return fault; }
    public void setFault(String fault) { this.fault = fault; }
    public LocalDate getReceivedDate() { return receivedDate; }
    public void setReceivedDate(LocalDate receivedDate) { this.receivedDate = receivedDate; }
    public LocalDate getEstCompletionDate() { return estCompletionDate; }
    public void setEstCompletionDate(LocalDate estCompletionDate) { this.estCompletionDate = estCompletionDate; }
    public String getTechnician() { return technician; }
    public void setTechnician(String technician) { this.technician = technician; }
    public BigDecimal getEstCharge() { return estCharge; }
    public void setEstCharge(BigDecimal estCharge) { this.estCharge = estCharge; }
    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }
    public BigDecimal getFinalCharge() { return finalCharge; }
    public void setFinalCharge(BigDecimal finalCharge) { this.finalCharge = finalCharge; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}