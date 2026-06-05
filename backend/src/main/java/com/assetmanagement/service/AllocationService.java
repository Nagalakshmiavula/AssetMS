package com.assetmanagement.service;

import com.assetmanagement.dto.AssignmentRequest;
import com.assetmanagement.entity.Asset;
import com.assetmanagement.entity.AssetAllocation;
import com.assetmanagement.entity.Employee;
import com.assetmanagement.repository.AllocationRepository;
import com.assetmanagement.repository.AssetRepository;
import com.assetmanagement.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class AllocationService {

    private final AllocationRepository allocationRepository;
    private final AssetRepository assetRepository;
    private final EmployeeRepository employeeRepository;

    public AllocationService(AllocationRepository allocationRepository,
            AssetRepository assetRepository,
            EmployeeRepository employeeRepository) {
        this.allocationRepository = allocationRepository;
        this.assetRepository = assetRepository;
        this.employeeRepository = employeeRepository;
    }

    public String assignAsset(AssignmentRequest request) {
        Optional<Asset> optionalAsset = assetRepository.findById(request.getAssetId());
        Optional<Employee> optionalEmployee = employeeRepository.findById(request.getEmployeeId());

        if (optionalAsset.isEmpty()) {
            return "Asset not found";
        }
        if (optionalEmployee.isEmpty()) {
            return "Employee not found";
        }

        Asset asset = optionalAsset.get();
        if (!"AVAILABLE".equalsIgnoreCase(asset.getAssetStatus())) {
            return "Asset is not available";
        }

        Employee employee = optionalEmployee.get();

        AssetAllocation allocation = new AssetAllocation();
        allocation.setAsset(asset);
        allocation.setEmployee(employee);
        allocation.setAllocatedDate(request.getAssignedDate() == null ? LocalDate.now() : request.getAssignedDate());
        allocation.setReturnDeadline(request.getReturnDeadline());
        allocation.setAllocationStatus("ASSIGNED");
        allocation.setReturnRequestStatus("NONE");
        allocation.setReturnStatus("NOT_RETURNED");
        allocation.setExtensionStatus("NONE");

        allocationRepository.save(allocation);

        asset.setAssetStatus("ASSIGNED");
        assetRepository.save(asset);

        return "Asset assigned successfully";
    }

    public List<AssetAllocation> getAllAllocations() {
        List<AssetAllocation> allocations = allocationRepository.findAll();
        updateOverdueStatus(allocations);
        return allocationRepository.findAll();
    }

    public List<AssetAllocation> getOverdueAllocations() {
        List<AssetAllocation> overdue = allocationRepository.findByReturnDeadlineBeforeAndReturnedDateIsNull(LocalDate.now());
        for (AssetAllocation allocation : overdue) {
            allocation.setAllocationStatus("OVERDUE");
            Asset asset = allocation.getAsset();
            if (!"LOST".equalsIgnoreCase(asset.getAssetStatus()) && !"UNDER_REPAIR".equalsIgnoreCase(asset.getAssetStatus())) {
                asset.setAssetStatus("OVERDUE");
            }
            assetRepository.save(asset);
        }
        allocationRepository.saveAll(overdue);
        return overdue;
    }

    private void updateOverdueStatus(List<AssetAllocation> allocations) {
        for (AssetAllocation allocation : allocations) {
            if (allocation.getReturnedDate() == null) {
                if (allocation.getReturnDeadline() != null && LocalDate.now().isAfter(allocation.getReturnDeadline())) {
                    allocation.setAllocationStatus("OVERDUE");
                    Asset asset = allocation.getAsset();
                    if (!"LOST".equalsIgnoreCase(asset.getAssetStatus()) && !"UNDER_REPAIR".equalsIgnoreCase(asset.getAssetStatus())) {
                        asset.setAssetStatus("OVERDUE");
                    }
                    assetRepository.save(asset);
                } else {
                    allocation.setAllocationStatus("ASSIGNED");
                    Asset asset = allocation.getAsset();
                    if (!"DAMAGED".equalsIgnoreCase(asset.getAssetStatus())
                            && !"LOST".equalsIgnoreCase(asset.getAssetStatus())
                            && !"UNDER_REPAIR".equalsIgnoreCase(asset.getAssetStatus())) {
                        asset.setAssetStatus("ASSIGNED");
                    }
                    assetRepository.save(asset);
                }
            } else {
                allocation.setAllocationStatus("RETURNED");
            }
        }
        allocationRepository.saveAll(allocations);
    }

    public List<AssetAllocation> getEmployeeHistory(Long empId) {
        List<AssetAllocation> allocations = allocationRepository.findByEmployeeEmpIdOrderByAllocatedDateDesc(empId);
        updateOverdueStatus(allocations);
        return allocationRepository.findByEmployeeEmpIdOrderByAllocatedDateDesc(empId);
    }

    public String unassignAsset(Long allocationId) {
        Optional<AssetAllocation> optionalAllocation = allocationRepository.findById(allocationId);
        if (optionalAllocation.isEmpty()) {
            return "Allocation not found";
        }

        AssetAllocation allocation = optionalAllocation.get();
        if (allocation.getReturnedDate() != null) {
            return "Asset is already unassigned";
        }

        allocation.setReturnedDate(LocalDate.now());
        allocation.setAllocationStatus("UNASSIGNED");
        allocation.setReturnStatus("UNASSIGNED");
        allocation.setReturnRequestStatus("NONE");
        allocationRepository.save(allocation);

        Asset asset = allocation.getAsset();
        if (!"LOST".equalsIgnoreCase(asset.getAssetStatus())) {
            asset.setAssetStatus("AVAILABLE");
            assetRepository.save(asset);
        }

        return "Asset unassigned successfully";
    }

    public void markAssetAsLost(Long assetId) {
        List<AssetAllocation> activeAllocations = allocationRepository.findByAssetAssetIdAndReturnedDateIsNull(assetId);
        for (AssetAllocation allocation : activeAllocations) {
            allocation.setReturnedDate(LocalDate.now());
            allocation.setAllocationStatus("UNASSIGNED");
            allocation.setReturnStatus("LOST");
            allocation.setReturnRequestStatus("NONE");
        }
        allocationRepository.saveAll(activeAllocations);
    }

    public boolean employeeHasActiveAssets(Long empId) {
        return allocationRepository.existsByEmployeeEmpIdAndReturnedDateIsNull(empId);
    }
}
