package org.example.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "repair_parts")
public class RepairPart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "repair_id", nullable = false, length = 20)
    private String repairId;

    @Column(name = "part_id", nullable = false, length = 20)
    private String partId;

    @Column(nullable = false)
    private int qty;

    @Column(name = "unit_price_at_alloc", nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPriceAtAlloc;

    public RepairPart() {}

    public RepairPart(String repairId, String partId, int qty, BigDecimal unitPriceAtAlloc) {
        this.repairId = repairId;
        this.partId = partId;
        this.qty = qty;
        this.unitPriceAtAlloc = unitPriceAtAlloc;
    }

    public BigDecimal getLineTotal() {
        return unitPriceAtAlloc.multiply(BigDecimal.valueOf(qty));
    }

    // Getters / setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getRepairId() { return repairId; }
    public void setRepairId(String repairId) { this.repairId = repairId; }
    public String getPartId() { return partId; }
    public void setPartId(String partId) { this.partId = partId; }
    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }
    public BigDecimal getUnitPriceAtAlloc() { return unitPriceAtAlloc; }
    public void setUnitPriceAtAlloc(BigDecimal unitPriceAtAlloc) { this.unitPriceAtAlloc = unitPriceAtAlloc; }
}