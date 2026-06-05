import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { EmployeeService } from '../../services/employee.service';
import { AllocationService } from '../../services/allocation.service';
import { TicketService } from '../../services/ticket.service';

@Component({
  selector: 'app-employee-dashboard',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './employee-dashboard.component.html',
  styleUrl: './employee-dashboard.component.css'
})
export class EmployeeDashboardComponent implements OnInit {
  profile: any = null;
  assignedAssets: any[] = [];
  returnedAssets: any[] = [];
  overdueAssets: any[] = [];
  myTickets: any[] = [];

  constructor(
    private employeeService: EmployeeService,
    private allocationService: AllocationService,
    private ticketService: TicketService
  ) { }

  ngOnInit(): void {
    const userId = Number(localStorage.getItem('userId'));

    this.employeeService.getEmployees().subscribe((employees) => {
      this.profile = employees.find((e) => e.empId === userId) || null;
    });

    this.allocationService.getAllocations().subscribe((allocations) => {
      const myAllocations = allocations.filter((a) => a.employee?.empId === userId);
      this.assignedAssets = myAllocations.filter((a) => !a.returnedDate);
      this.returnedAssets = myAllocations.filter((a) => !!a.returnedDate);
      this.overdueAssets = myAllocations.filter((a) => a.allocationStatus === 'OVERDUE');
    });

    this.ticketService.getTickets().subscribe((tickets) => {
      this.myTickets = tickets.filter((t) => t.employee?.empId === userId);
    });
  }
}
