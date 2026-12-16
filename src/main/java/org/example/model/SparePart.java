package org.example.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "spare_parts")
public class SparePart {

    @Id
    @Column(name = "part_id", length = 20)
    private String partId;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 50)
    private String category;

    @Column(name = "compatible_device", length = 100)
    private String compatibleDevice;

    @Column(name = "unit_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;

    @Column(name = "stock_qty", nullable = false)
    private int stockQty;

    @Column(name = "reorder_level", nullable = false)
    private int reorderLevel;

    public SparePart() {}

    public SparePart(String partId, String name, String category, String compatibleDevice, BigDecimal unitPrice, int stockQty, int reorderLevel) {
        this.partId = partId;
        this.name = name;
        this.category = category;
        this.compatibleDevice = compatibleDevice;
        this.unitPrice = unitPrice;
        this.stockQty = stockQty;
        this.reorderLevel = reorderLevel;
    }

    public boolean isLowStock() {
        return stockQty <= reorderLevel;
    }

    @Override
    public String toString() {
        return partId + " - " + name + " (Rs. " + unitPrice + ")";
    }

    // Getters / setters
    public String getPartId() { return partId; }
    public void setPartId(String partId) { this.partId = partId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getCompatibleDevice() { return compatibleDevice; }
    public void setCompatibleDevice(String compatibleDevice) { this.compatibleDevice = compatibleDevice; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
    public int getStockQty() { return stockQty; }
    public void setStockQty(int stockQty) { this.stockQty = stockQty; }
    public int getReorderLevel() { return reorderLevel; }
    public void setReorderLevel(int reorderLevel) { this.reorderLevel = reorderLevel; }
}