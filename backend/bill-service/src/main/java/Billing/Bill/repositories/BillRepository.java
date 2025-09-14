package Billing.Bill.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import Billing.Bill.models.Bill;

@Repository
public interface BillRepository extends JpaRepository<Bill, Integer> {
    // Additional query methods can be added here if needed
}