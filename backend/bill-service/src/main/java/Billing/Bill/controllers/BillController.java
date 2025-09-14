package Billing.Bill.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import Billing.Bill.models.Bill;
import Billing.Bill.services.BillService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/bill")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Bill Management", description = "APIs for managing customer bills and payments")
public class BillController {

    @Autowired
    private BillService billService;

    public BillController(BillService billService) {
        this.billService = billService;
    }

    @GetMapping
    @Operation(summary = "Get all bills", description = "Retrieve a list of all customer bills")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved bills")
    public List<Bill> getAllBill() {
        return billService.getAllBill();
    }

    @GetMapping("/{billId}")
    @Operation(summary = "Get bill by ID", description = "Retrieve a specific bill by its ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved bill"),
        @ApiResponse(responseCode = "404", description = "Bill not found")
    })
    public Optional<Bill> getBillById(
            @Parameter(description = "ID of the bill to retrieve") @PathVariable int billId) {
        return billService.getBillById(billId);
    }

    @PostMapping
    @Operation(summary = "Create new bill", description = "Create a new customer bill and return it with generated ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Bill created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid bill data")
    })
    public Bill createBill(
            @Parameter(description = "Bill object to be created") @RequestBody Bill bill) {
        System.out.println("Data received: " + bill);
        return billService.createBill(bill); // return saved bill with auto-generated ID
    }

    @DeleteMapping("/{billId}")
    @Operation(summary = "Delete bill", description = "Delete a bill by its ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Bill deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Bill not found")
    })
    public void deleteBillById(
            @Parameter(description = "ID of the bill to delete") @PathVariable int billId) {
        billService.deleteBillById(billId);
    }

    @PutMapping("/pay/{billId}")
    @Operation(summary = "Pay bill", description = "Mark a bill as paid by updating its payment status")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Bill payment status updated successfully"),
        @ApiResponse(responseCode = "404", description = "Bill not found")
    })
    public void payBill(
            @Parameter(description = "ID of the bill to mark as paid") @PathVariable int billId) {
        billService.payBill(billId);
    }
}