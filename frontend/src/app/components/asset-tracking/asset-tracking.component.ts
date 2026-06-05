import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AllocationService } from '../../services/allocation.service';
import { AssetService } from '../../services/asset.service';

@Component({
  selector: 'app-asset-tracking',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './asset-tracking.component.html',
  styleUrl: './asset-tracking.component.css'
})
export class AssetTrackingComponent implements OnInit {
  rows: any[] = [];
  filteredRows: any[] = [];
  activeFilter: 'ALL' | 'AVAILABLE' | 'ASSIGNED' | 'OVERDUE' | 'LOST' | 'DAMAGED' = 'ALL';
  searchText = '';

  constructor(private allocationService: AllocationService, private assetService: AssetService) { }

  ngOnInit(): void {
    this.loadAllocations();
  }

  loadAllocations(): void {
    this.assetService.getAssets().subscribe((assets) => {
      this.allocationService.getAllocations().subscribe((allocations) => {
        const activeByAssetId = new Map<number, any>();
        allocations
          .filter((allocation) => !allocation.returnedDate)
          .forEach((allocation) => activeByAssetId.set(allocation.asset?.assetId, allocation));

        this.rows = assets.map((asset) => {
          const activeAllocation = activeByAssetId.get(asset.assetId);
          const status = this.computeStatus(asset, activeAllocation);

          return {
            assetCode: asset.assetCode,
            assetName: asset.assetName,
            category: asset.category,
            employeeName: activeAllocation?.employee?.name || '-',
            returnDeadline: activeAllocation?.returnDeadline || '-',
            status
          };
        });

        this.applyFilter();
      });
    });
  }

  computeStatus(asset: any, allocation: any): string {
    if (asset.assetStatus === 'LOST') {
      return 'LOST';
    }
    if (asset.assetStatus === 'UNDER_REPAIR' || asset.assetStatus === 'DAMAGED') {
      return 'DAMAGED';
    }
    if (allocation?.returnDeadline && new Date() > new Date(allocation.returnDeadline)) {
      return 'OVERDUE';
    }
    if (allocation) {
      return 'ASSIGNED';
    }
    if (asset.assetStatus === 'AVAILABLE') {
      return 'AVAILABLE';
    }
    return 'UNASSIGNED';
  }

  setFilter(filter: 'ALL' | 'AVAILABLE' | 'ASSIGNED' | 'OVERDUE' | 'LOST' | 'DAMAGED'): void {
    this.activeFilter = filter;
    this.applyFilter();
  }

  applyFilter(): void {
    const searchText = this.searchText.toLowerCase();

    this.filteredRows = this.rows.filter((row) => {
      const matchesFilter = this.activeFilter === 'ALL' || row.status === this.activeFilter;
      const matchesSearch =
        row.assetName.toLowerCase().includes(searchText) ||
        String(row.assetCode || '').toLowerCase().includes(searchText) ||
        row.employeeName.toLowerCase().includes(searchText);

      return matchesFilter && matchesSearch;
    });
  }

  search(text: string): void {
    this.searchText = text;
    this.applyFilter();
  }

  getStatusClass(status: string): string {
    if (status === 'AVAILABLE') {
      return 'badge-success';
    }
    if (status === 'ASSIGNED') {
      return 'badge-assigned';
    }
    if (status === 'OVERDUE') {
      return 'badge-overdue';
    }
    if (status === 'LOST') {
      return 'badge-lost';
    }
    if (status === 'DAMAGED') {
      return 'badge-repair';
    }
    return 'badge-returned';
  }
}
