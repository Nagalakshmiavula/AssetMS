import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { AssetService } from '../../services/asset.service';
import { EmployeeService } from '../../services/employee.service';
import { AllocationService } from '../../services/allocation.service';

@Component({
  selector: 'app-asset-assignment',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './asset-assignment.component.html',
  styleUrl: './asset-assignment.component.css'
})
export class AssetAssignmentComponent implements OnInit {
  categories = ['Laptop', 'Mouse', 'Keyboard', 'Monitor', 'Mobile', 'Charger', 'Headset'];
  assets: any[] = [];
  employees: any[] = [];
  message = '';

  assignmentForm = this.fb.group({
    category: ['Laptop', Validators.required],
    assetId: ['', Validators.required],
    employeeId: ['', Validators.required],
    returnDeadline: ['', Validators.required]
  });

  constructor(
    private fb: FormBuilder,
    private assetService: AssetService,
    private employeeService: EmployeeService,
    private allocationService: AllocationService
  ) { }

  ngOnInit(): void {
    this.loadAssetsAndEmployees();
  }

  loadAssetsAndEmployees(): void {
    this.loadAvailableAssetsByCategory(this.assignmentForm.value.category || 'Laptop');

    this.employeeService.getEmployees().subscribe((employees) => {
      this.employees = employees;
    });
  }

  loadAvailableAssetsByCategory(category: string): void {
    this.assetService.getAvailableAssets(category).subscribe((assets) => {
      this.assets = assets.filter((a) => a.assetStatus === 'AVAILABLE');
    });
  }

  onCategoryChange(category: string): void {
    this.assignmentForm.patchValue({ assetId: '' });
    this.loadAvailableAssetsByCategory(category);
  }

  onAssign(): void {
    if (this.assignmentForm.invalid) {
      this.message = 'Please fill all fields';
      return;
    }

    const payload = {
      ...this.assignmentForm.value,
      assetId: Number(this.assignmentForm.value.assetId),
      employeeId: Number(this.assignmentForm.value.employeeId),
      assignedDate: new Date().toISOString().slice(0, 10)
    };

    this.allocationService.assignAsset(payload).subscribe((res) => {
      this.message = res;
      this.assignmentForm.patchValue({
        assetId: '',
        employeeId: '',
        returnDeadline: ''
      });
      this.loadAssetsAndEmployees();
    });
  }
}
