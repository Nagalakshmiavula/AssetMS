import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { TicketService } from '../../services/ticket.service';
import { AssetService } from '../../services/asset.service';
import { AllocationService } from '../../services/allocation.service';

@Component({
  selector: 'app-ticket-management',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './ticket-management.component.html',
  styleUrl: './ticket-management.component.css'
})
export class TicketManagementComponent implements OnInit {
  role = localStorage.getItem('role');
  tickets: any[] = [];
  myAssets: any[] = [];
  message = '';
  selectedAssetName = '';

  ticketForm = this.fb.group({
    employeeId: [Number(localStorage.getItem('userId')) || 0, Validators.required],
    assetId: ['', Validators.required],
    issueType: ['DAMAGED', Validators.required],
    issueDescription: ['', [Validators.required, Validators.minLength(10)]]
  });

  constructor(
    private fb: FormBuilder,
    private ticketService: TicketService,
    private allocationService: AllocationService,
    private assetService: AssetService
  ) { }

  ngOnInit(): void {
    this.loadTickets();
    this.loadMyAssets();
    this.ticketForm.get('assetId')?.valueChanges.subscribe(() => this.updateAssetName());
  }

  updateAssetName(): void {
    const assetId = this.ticketForm.get('assetId')?.value;
    const asset = this.myAssets.find(a => String(a.assetId) === String(assetId));
    this.selectedAssetName = asset ? asset.assetName : '';
  }

  loadTickets(): void {
    this.ticketService.getTickets().subscribe((res) => {
      if (this.role === 'ADMIN') {
        this.tickets = res;
      } else {
        const userId = Number(localStorage.getItem('userId'));
        this.tickets = res.filter((t) => t.employee?.empId === userId);
      }
    });
  }

  loadMyAssets(): void {
    if (this.role !== 'EMPLOYEE') {
      return;
    }

    const userId = Number(localStorage.getItem('userId'));
    this.allocationService.getAllocations().subscribe((rows) => {
      this.myAssets = rows
        .filter((r) => r.employee?.empId === userId && !r.returnedDate)
        .map((r) => r.asset);
    });
  }

  createTicket(): void {
    if (this.ticketForm.invalid) {
      const assetId = this.ticketForm.get('assetId')?.value;
      const issue = this.ticketForm.get('issueDescription')?.value;
      if (!assetId) {
        this.message = '❌ Please select an asset';
      } else if (!issue || issue.length < 10) {
        this.message = '❌ Issue description must be at least 10 characters';
      } else {
        this.message = '❌ Please fill all required fields';
      }
      return;
    }

    const payload = {
      employeeId: this.ticketForm.value.employeeId,
      assetId: Number(this.ticketForm.value.assetId),
      issueType: this.ticketForm.value.issueType,
      issueDescription: this.ticketForm.value.issueDescription
    };

    this.ticketService.createTicket(payload).subscribe({
      next: (res) => {
        this.message = '✅ Ticket created successfully';
        this.ticketForm.patchValue({ assetId: '', issueType: 'DAMAGED', issueDescription: '' });
        this.selectedAssetName = '';
        this.loadTickets();
        this.loadMyAssets();
        setTimeout(() => { this.message = ''; }, 3000);
      },
      error: (err) => {
        this.message = '❌ Error creating ticket: ' + (err.error?.message || err.message || 'Unknown error');
      }
    });
  }

  updateStatus(id: number, status: string): void {
    this.ticketService.updateTicketStatus(id, status).subscribe(() => this.loadTickets());
  }

  getBadgeClass(status: string): string {
    if (status === 'PENDING') {
      return 'badge-pending';
    }
    if (status === 'UNDER_REPAIR') {
      return 'badge-repair';
    }
    if (status === 'UNDER_REVIEW') {
      return 'badge-assigned';
    }
    if (status === 'RESOLVED') {
      return 'badge-success';
    }
    return 'badge-returned';
  }

  getAssetName(assetId: string): string {
    if (!assetId) return '';
    const selectedAsset = this.myAssets.find((asset) => String(asset.assetId) === String(assetId));
    return selectedAsset?.assetName || '';
  }
}
