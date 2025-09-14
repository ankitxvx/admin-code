package com.example.complaint.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.complaint.models.Complaint;
import com.example.complaint.services.ComplaintService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/complaints")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Complaint Management", description = "APIs for managing customer complaints")
public class ComplaintController {

    @Autowired
    private ComplaintService complaintService;

    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    // Get all complaints
    @GetMapping
    @Operation(summary = "Get all complaints", description = "Retrieve a list of all customer complaints")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved complaints")
    public List<Complaint> getAllComplaints() {
        return complaintService.getComplaints();
    }

    // Get a specific complaint by complaint ID
    @GetMapping("/{complaintId}")
    @Operation(summary = "Get complaint by ID", description = "Retrieve a specific complaint by its ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved complaint"),
        @ApiResponse(responseCode = "404", description = "Complaint not found")
    })
    public Optional<Complaint> getComplaintById(
            @Parameter(description = "ID of the complaint to retrieve") @PathVariable int complaintId) {
        return complaintService.getComplaintById(complaintId);
    }

    // Create a new complaint
    @PostMapping
    @Operation(summary = "Create new complaint", description = "Create a new customer complaint")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Complaint created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid complaint data")
    })
    public void createComplaint(
            @Parameter(description = "Complaint object to be created") @RequestBody Complaint complaint) {
        complaintService.createComplaint(complaint);
    }

    // Delete a complaint by ID
    @DeleteMapping("/{complaintId}")
    @Operation(summary = "Delete complaint", description = "Delete a complaint by its ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Complaint deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Complaint not found")
    })
    public void deleteComplaint(
            @Parameter(description = "ID of the complaint to delete") @PathVariable int complaintId) {
        complaintService.deleteComplaintById(complaintId);
    }

    // Get list of all possible statuses
    @GetMapping("/status")
    @Operation(summary = "Get available statuses", description = "Retrieve all available complaint statuses")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved statuses")
    public List<String> getAllStatuses() {
        return List.of("Pending", "In Progress", "Resolved", "Closed");
    }

    // Update status of a complaint
    @PutMapping("/{complaintId}/status")
    @Operation(summary = "Update complaint status", description = "Update the status of a specific complaint")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Status updated successfully"),
        @ApiResponse(responseCode = "404", description = "Complaint not found"),
        @ApiResponse(responseCode = "400", description = "Invalid status")
    })
    public void updateComplaintStatus(
            @Parameter(description = "ID of the complaint to update") @PathVariable int complaintId, 
            @Parameter(description = "Status update request") @RequestBody Map<String, String> request) {
        String status = request.get("status");
        complaintService.updateStatus(complaintId, status);
    }
}