package Billing.Bill.models;

import jakarta.persistence.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name = "bills")
@Schema(description = "Customer bill entity")
public class Bill {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique identifier for the bill", example = "1")
    private int billId;
    
    @Column(nullable = false)
    @Schema(description = "Consumer ID", example = "12345", required = true)
    private Integer consumerId;
    
    @Column(nullable = false)
    @Schema(description = "Previous due amount", example = "100.0", required = true)
    private double dueAmount;
    
    @Column(nullable = false)
    @Schema(description = "Payment status", example = "PENDING", allowableValues = {"PENDING", "PAID"})
    private String isPaid = "PENDING";
    
    @Column(nullable = false)
    @Schema(description = "Current payable amount", example = "500.0", required = true)
    private double payableAmount;
    
    @Column(nullable = false)
    @Schema(description = "Total amount after adjusting dues", example = "400.0")
    private double totalAmount;
    
    @Column(nullable = false)
    @Schema(description = "Billing month", example = "September 2025", required = true)
    private String billingMonth;
    
    // Default constructor
    public Bill() {}
    
    // Constructor with all fields except ID (for creation)
    public Bill(Integer consumerId, double dueAmount, String isPaid, 
                double payableAmount, double totalAmount, String billingMonth) {
        this.consumerId = consumerId;
        this.dueAmount = dueAmount;
        this.isPaid = isPaid != null ? isPaid : "PENDING";
        this.payableAmount = payableAmount;
        this.totalAmount = totalAmount;
        this.billingMonth = billingMonth;
    }

    // Getters and Setters
    public int getBillId() {
        return billId;
    }

    public void setBillId(int billId) {
        this.billId = billId;
    }

    public Integer getConsumerId() {
        return consumerId;
    }

    public void setConsumerId(Integer consumerId) {
        this.consumerId = consumerId;
    }

    public double getDueAmount() {
        return dueAmount;
    }

    public void setDueAmount(double dueAmount) {
        this.dueAmount = dueAmount;
    }

    public String getIsPaid() {
        return isPaid;
    }

    public void setIsPaid(String isPaid) {
        this.isPaid = isPaid;
    }

    public double getPayableAmount() {
        return payableAmount;
    }

    public void setPayableAmount(double payableAmount) {
        this.payableAmount = payableAmount;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getBillingMonth() {
        return billingMonth;
    }

    public void setBillingMonth(String billingMonth) {
        this.billingMonth = billingMonth;
    }

    @Override
    public String toString() {
        return "Bill{" +
                "billId=" + billId +
                ", consumerId=" + consumerId +
                ", dueAmount=" + dueAmount +
                ", isPaid='" + isPaid + '\'' +
                ", payableAmount=" + payableAmount +
                ", totalAmount=" + totalAmount +
                ", billingMonth='" + billingMonth + '\'' +
                '}';
    }
}