import { Component, OnDestroy, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AllocationService } from '../../services/allocation.service';
import { TicketService } from '../../services/ticket.service';
import { DashboardService } from '../../services/dashboard.service';

@Component({
  selector: 'app-admin-dashboard',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './admin-dashboard.component.html',
  styleUrl: './admin-dashboard.component.css'
})
export class AdminDashboardComponent implements OnInit, OnDestroy {
  totalEmployees = 0;
  totalAssets = 0;
  assignedAssets = 0;
  availableAssets = 0;
  overdueAssets = 0;
  lostAssets = 0;
  openTickets = 0;

  recentAllocations: any[] = [];
  overdueList: any[] = [];
  openTicketsList: any[] = [];
  refreshHandle: any;

  constructor(
    private allocationService: AllocationService,
    private ticketService: TicketService,
    private dashboardService: DashboardService
  ) { }

  ngOnInit(): void {
    this.loadDashboard();
    this.refreshHandle = setInterval(() => this.loadDashboard(), 15000);
  }

  ngOnDestroy(): void {
    if (this.refreshHandle) {
      clearInterval(this.refreshHandle);
    }
  }

  loadDashboard(): void {
    this.dashboardService.getCounts().subscribe((counts) => {
      this.totalEmployees = counts.totalEmployees;
      this.totalAssets = counts.totalAssets;
      this.assignedAssets = counts.assignedAssets;
      this.availableAssets = counts.availableAssets;
      this.overdueAssets = counts.overdueAssets;
      this.lostAssets = counts.lostAssets;
      this.openTickets = counts.openTickets;
    });

    this.allocationService.getAllocations().subscribe((allocations) => {
      this.recentAllocations = allocations.slice(-5).reverse();
    });

    this.allocationService.getOverdueAllocations().subscribe((overdue) => {
      this.overdueList = overdue;
    });

    this.ticketService.getTickets().subscribe((tickets) => {
      this.openTicketsList = tickets.filter((t) => t.ticketStatus !== 'CLOSED');
    });
  }
}
