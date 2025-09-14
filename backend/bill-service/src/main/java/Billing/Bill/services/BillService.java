package Billing.Bill.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import Billing.Bill.models.Bill;
import Billing.Bill.repositories.BillRepository;

import java.util.List;
import java.util.Optional;

@Service
public class BillService {

    @Autowired
    private BillRepository billRepository;

    public BillService(BillRepository billRepository) {
        this.billRepository = billRepository;
    }

    // Get all bills
    public List<Bill> getAllBill() {
        return billRepository.findAll();
    }

    // Get bill by ID
    public Optional<Bill> getBillById(int billId) {
        return billRepository.findById(billId);
    }

    // Create a new bill
    public Bill createBill(Bill bill) {
        if (bill.getIsPaid() == null || bill.getIsPaid().isEmpty()) {
            bill.setIsPaid("PENDING");
        }
        return billRepository.save(bill);
    }

    // Delete bill by ID
    public void deleteBillById(int billId) {
        billRepository.deleteById(billId);
    }

    // Pay bill (update status to PAID)
    public void payBill(int billId) {
        Optional<Bill> billOptional = billRepository.findById(billId);
        if (billOptional.isPresent()) {
            Bill bill = billOptional.get();
            bill.setIsPaid("PAID");
            billRepository.save(bill);
        }
    }
}