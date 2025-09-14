import { Component } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-admin-add-bill',
  templateUrl: './admin-add-bill.component.html',
  styleUrls: ['./admin-add-bill.component.css']
})
export class AdminAddBillComponent {
  bill = {
    consumerId: null,
    dueAmount: 0,
    isPaid: 'PENDING',
    payableAmount: 0,
    totalAmount: 0,
    billingMonth: '',
  };

  message = '';
  generatedBillId: number | null = null; // store acknowledgement

  constructor(private http: HttpClient) {}

  calculateTotalAmount(): void {
    this.bill.totalAmount = this.bill.payableAmount - this.bill.dueAmount;
  }

  async submitBill(): Promise<void> {
    this.calculateTotalAmount();

    try {
      const savedBill: any = await this.http.post('http://localhost:8082/api/bill', this.bill).toPromise();
      this.generatedBillId = savedBill.billId; // ✅ backend-generated ID
      this.message = 'Bill added successfully!';
      
      // Reset form except acknowledgement
      this.bill = {
        consumerId: null,
        dueAmount: 0,
        isPaid: 'PENDING',
        payableAmount: 0,
        totalAmount: 0,
        billingMonth: '',
      };
    } catch (error) {
      console.error('Error adding bill:', error);
      this.message = 'Failed to add bill.';
    }
  }
}