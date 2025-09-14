import { Component } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-delete-bill',
  templateUrl: './delete-bill.component.html',
  styleUrls: ['./delete-bill.component.css']
})
export class DeleteBillComponent {
  billId: number | null = null;
  message: string = '';

  constructor(private http: HttpClient) {}

  deleteBill(): void {
    if (this.billId == null) {
      this.message = 'Please enter a Bill ID.';
      return;
    }

    this.http.delete(`http://localhost:8082/api/bill/${this.billId}`)
      .subscribe({
        next: () => {
          this.message = `Bill with ID ${this.billId} deleted successfully!`;
          this.billId = null;
        },
        error: (err) => {
          console.error('Error deleting bill:', err);
          this.message = 'Failed to delete bill. Please check the ID.';
        }
      });
  }
}