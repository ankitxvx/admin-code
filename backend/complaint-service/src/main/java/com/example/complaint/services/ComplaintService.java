package com.example.complaint.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.complaint.models.Complaint;
import com.example.complaint.repositories.ComplaintRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ComplaintService {

    @Autowired
    private ComplaintRepository complaintRepository;

    public ComplaintService(ComplaintRepository complaintRepository) {
        this.complaintRepository = complaintRepository;
    }

    // Get all complaints
    public List<Complaint> getComplaints() {
        return complaintRepository.findAll();
    }

    // Get complaint by ID
    public Optional<Complaint> getComplaintById(int complaintId) {
        return complaintRepository.findById(complaintId);
    }

    // Create a new complaint
    public Complaint createComplaint(Complaint complaint) {
        if (complaint.getComplaint_status() == null || complaint.getComplaint_status().isEmpty()) {
            complaint.setComplaint_status("Pending");
        }
        return complaintRepository.save(complaint);
    }

    // Delete complaint by ID
    public void deleteComplaintById(int complaintId) {
        complaintRepository.deleteById(complaintId);
    }

    // Update complaint status
    public void updateStatus(int complaintId, String status) {
        Optional<Complaint> complaintOptional = complaintRepository.findById(complaintId);
        if (complaintOptional.isPresent()) {
            Complaint complaint = complaintOptional.get();
            complaint.setComplaint_status(status);
            complaintRepository.save(complaint);
        }
    }
}