import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { AssetService } from '../../services/asset.service';

@Component({
  selector: 'app-asset-management',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './asset-management.component.html',
  styleUrl: './asset-management.component.css'
})
export class AssetManagementComponent implements OnInit {
  categories = ['Laptop', 'Mouse', 'Keyboard', 'Monitor', 'Mobile', 'Charger', 'Headset'];
  assets: any[] = [];
  filteredAssets: any[] = [];
  editingId: number | null = null;
  message = '';

  assetForm = this.fb.group({
    assetName: ['', Validators.required],
    category: ['Laptop', Validators.required],
    brand: ['', Validators.required],
    purchaseDate: ['', Validators.required],
    warrantyDate: ['', Validators.required],
    assetStatus: ['AVAILABLE', Validators.required],
    assetCondition: ['GOOD', Validators.required]
  });

  constructor(private fb: FormBuilder, private assetService: AssetService) { }

  ngOnInit(): void {
    this.loadAssets();
  }

  loadAssets(): void {
    this.assetService.getAssets().subscribe((res) => {
      this.assets = res;
      this.filteredAssets = res;
    });
  }

  onSave(): void {
    if (this.assetForm.invalid) {
      this.message = 'Please fill all required fields';
      return;
    }

    if (this.editingId !== null) {
      this.assetService.updateAsset(this.editingId, this.assetForm.value as any).subscribe(() => {
        this.message = 'Asset Updated Successfully';
        this.resetForm();
        this.loadAssets();
      });
    } else {
      this.assetService.addAsset(this.assetForm.value as any).subscribe(() => {
        this.message = 'Asset Added Successfully';
        this.resetForm();
        this.loadAssets();
      });
    }
  }

  onEdit(asset: any): void {
    this.editingId = asset.assetId;
    this.assetForm.patchValue(asset);
  }

  onDelete(id: number): void {
    this.assetService.deleteAsset(id).subscribe(() => this.loadAssets());
  }

  onSearch(text: string): void {
    const value = text.toLowerCase();
    this.filteredAssets = this.assets.filter((a) =>
      a.assetName.toLowerCase().includes(value) ||
      String(a.assetCode || '').toLowerCase().includes(value)
    );
  }

  resetForm(): void {
    this.editingId = null;
    this.assetForm.reset({ category: 'Laptop', assetStatus: 'AVAILABLE', assetCondition: 'GOOD' });
  }
}
