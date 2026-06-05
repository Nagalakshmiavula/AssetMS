import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { EmployeeService } from '../../services/employee.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-employee-management',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './employee-management.component.html',
  styleUrl: './employee-management.component.css'
})
export class EmployeeManagementComponent implements OnInit {
  employees: any[] = [];
  filteredEmployees: any[] = [];
  message = '';

  constructor(private employeeService: EmployeeService, private router: Router) { }

  ngOnInit(): void {
    this.loadEmployees();
  }

  loadEmployees(): void {
    this.employeeService.getEmployees().subscribe((res) => {
      this.employees = res;
      this.filteredEmployees = res;
    });
  }

  search(value: string): void {
    const searchText = value.toLowerCase();
    this.filteredEmployees = this.employees.filter((emp) =>
      emp.name.toLowerCase().includes(searchText) ||
      emp.employeeId.toLowerCase().includes(searchText) ||
      emp.role.toLowerCase().includes(searchText)
    );
  }

  deleteEmployee(id: number): void {
    if (!confirm('Are you sure you want to delete this employee?')) {
      return;
    }

    this.employeeService.deleteEmployee(id).subscribe((res) => {
      this.message = res;
      this.loadEmployees();
    });
  }

  viewDetails(id: number): void {
    this.router.navigate(['/employee-details', id]);
  }
}
