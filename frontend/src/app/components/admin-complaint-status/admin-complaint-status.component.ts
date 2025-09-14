import { HttpClient } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-admin-complaint-status',
  templateUrl: './admin-complaint-status.component.html',
  styleUrls: ['./admin-complaint-status.component.css']
})
export class AdminComplaintStatusComponent implements OnInit {

  complaints: any[] = [];
  statuses: string[] = [];

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    this.loadComplaints();
    this.loadComplaintStatuses();
  }

  loadComplaints(): void {
    this.http.get<any[]>('http://localhost:8081/api/complaints')
      .subscribe({
        next: data => this.complaints = data,
        error: err => console.error('Error fetching complaints:', err)
      });
  }

  loadComplaintStatuses(): void {
    this.http.get<string[]>('http://localhost:8081/api/complaints/status')
      .subscribe({
        next: data => this.statuses = data,
        error: err => console.error('Error fetching statuses:', err)
      });
  }

  updateStatus(complaint: any, newStatus: string): void {
    this.http.put(`http://localhost:8081/api/complaints/${complaint.complaintId}/status`, { status: newStatus })
      .subscribe({
        next: () => complaint.complaint_status = newStatus,
        error: err => console.error('Error updating status:', err)
      });
  }
}