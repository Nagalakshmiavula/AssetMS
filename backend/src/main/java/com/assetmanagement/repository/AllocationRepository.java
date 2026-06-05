package com.assetmanagement.repository;

import com.assetmanagement.entity.AssetAllocation;
import com.assetmanagement.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface AllocationRepository extends JpaRepository<AssetAllocation, Long> {

    List<AssetAllocation> findByEmployee(Employee employee);

    List<AssetAllocation> findByAllocationStatus(String allocationStatus);

    List<AssetAllocation> findByReturnDeadlineBeforeAndReturnedDateIsNull(LocalDate date);

    List<AssetAllocation> findByReturnDeadline(LocalDate date);

    List<AssetAllocation> findByEmployeeEmpIdOrderByAllocatedDateDesc(Long empId);

    List<AssetAllocation> findByAssetAssetIdAndReturnedDateIsNull(Long assetId);

    boolean existsByEmployeeEmpIdAndReturnedDateIsNull(Long empId);
}
