import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute } from '@angular/router';
import { EmployeeService } from '../../services/employee.service';
import { AllocationService } from '../../services/allocation.service';

@Component({
  selector: 'app-employee-details',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './employee-details.component.html',
  styleUrl: './employee-details.component.css'
})
export class EmployeeDetailsComponent implements OnInit {
  details: any = null;
  message = '';
  private employeeId = 0;

  constructor(
    private route: ActivatedRoute,
    private employeeService: EmployeeService,
    private allocationService: AllocationService
  ) { }

  ngOnInit(): void {
    this.employeeId = Number(this.route.snapshot.paramMap.get('id'));
    if (!this.employeeId) {
      return;
    }

    this.loadEmployeeDetails();
  }

  loadEmployeeDetails(): void {
    this.employeeService.getEmployeeDetails(this.employeeId).subscribe((res) => {
      this.details = res;
    });
  }

  unassignAsset(allocationId: number): void {
    if (!confirm('Are you sure you want to unassign this asset?')) {
      return;
    }

    this.allocationService.unassignAsset(allocationId).subscribe((res) => {
      this.message = res;
      this.loadEmployeeDetails();
    });
  }
}
