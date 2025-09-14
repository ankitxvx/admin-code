package com.example.complaint.models;

import jakarta.persistence.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name = "complaints")
@Schema(description = "Customer complaint entity")
public class Complaint {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique identifier for the complaint", example = "1")
    private int complaintId;
    
    @Column(nullable = false)
    @Schema(description = "Consumer number", example = "CON123456", required = true)
    private String consumerNumber;
    
    @Column(nullable = false)
    @Schema(description = "Customer name", example = "John Doe", required = true)
    private String customerName;
    
    @Column(nullable = false)
    @Schema(description = "Customer mobile number", example = "9876543210", required = true)
    private String mobileNumber;
    
    @Column(nullable = false)
    @Schema(description = "Customer address", example = "123 Main Street", required = true)
    private String address;
    
    @Schema(description = "Landmark near customer address", example = "Near Central Park")
    private String landmark;
    
    @Column(nullable = false)
    @Schema(description = "Complaint category", example = "Electrical", required = true)
    private String category;
    
    @Column(nullable = false)
    @Schema(description = "Type of complaint", example = "Power Outage", required = true)
    private String complaintType;
    
    @Column(nullable = false, columnDefinition = "TEXT")
    @Schema(description = "Detailed problem description", example = "No power supply since yesterday evening", required = true)
    private String problem;
    
    @Column(nullable = false)
    @Schema(description = "Current status of the complaint", example = "Pending", allowableValues = {"Pending", "In Progress", "Resolved", "Closed"})
    private String complaint_status = "Pending";
    
    // Default constructor
    public Complaint() {}
    
    // Constructor with all fields except ID (for creation)
    public Complaint(String consumerNumber, String customerName, String mobileNumber, 
                    String address, String landmark, String category, String complaintType, 
                    String problem, String complaint_status) {
        this.consumerNumber = consumerNumber;
        this.customerName = customerName;
        this.mobileNumber = mobileNumber;
        this.address = address;
        this.landmark = landmark;
        this.category = category;
        this.complaintType = complaintType;
        this.problem = problem;
        this.complaint_status = complaint_status != null ? complaint_status : "Pending";
    }

    // Getters and Setters
    public int getComplaintId() {
        return complaintId;
    }

    public void setComplaintId(int complaintId) {
        this.complaintId = complaintId;
    }

    public String getConsumerNumber() {
        return consumerNumber;
    }

    public void setConsumerNumber(String consumerNumber) {
        this.consumerNumber = consumerNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getLandmark() {
        return landmark;
    }

    public void setLandmark(String landmark) {
        this.landmark = landmark;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getComplaintType() {
        return complaintType;
    }

    public void setComplaintType(String complaintType) {
        this.complaintType = complaintType;
    }

    public String getProblem() {
        return problem;
    }

    public void setProblem(String problem) {
        this.problem = problem;
    }

    public String getComplaint_status() {
        return complaint_status;
    }

    public void setComplaint_status(String complaint_status) {
        this.complaint_status = complaint_status;
    }
}