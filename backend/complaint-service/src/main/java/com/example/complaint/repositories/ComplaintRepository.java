package com.example.complaint.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.complaint.models.Complaint;

@Repository
public interface ComplaintRepository extends JpaRepository<Complaint, Integer> {
    // Additional query methods can be added here if needed
}