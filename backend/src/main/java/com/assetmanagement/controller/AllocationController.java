package com.assetmanagement.controller;

import com.assetmanagement.dto.AssignmentRequest;
import com.assetmanagement.entity.AssetAllocation;
import com.assetmanagement.service.AllocationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/allocations")
public class AllocationController {

    private final AllocationService allocationService;

    public AllocationController(AllocationService allocationService) {
        this.allocationService = allocationService;
    }

    @PostMapping
    public ResponseEntity<String> assignAsset(@RequestBody AssignmentRequest request) {
        return ResponseEntity.ok(allocationService.assignAsset(request));
    }

    @GetMapping
    public ResponseEntity<List<AssetAllocation>> getAllAllocations() {
        return ResponseEntity.ok(allocationService.getAllAllocations());
    }

    @GetMapping("/overdue")
    public ResponseEntity<List<AssetAllocation>> getOverdueAllocations() {
        return ResponseEntity.ok(allocationService.getOverdueAllocations());
    }

    @GetMapping("/employee/{empId}")
    public ResponseEntity<List<AssetAllocation>> getEmployeeHistory(@PathVariable Long empId) {
        return ResponseEntity.ok(allocationService.getEmployeeHistory(empId));
    }

    @PutMapping("/{allocationId}/unassign")
    public ResponseEntity<String> unassignAsset(@PathVariable Long allocationId) {
        return ResponseEntity.ok(allocationService.unassignAsset(allocationId));
    }
}
