package com.assetmanagement.controller;

import com.assetmanagement.dto.DashboardCountsResponse;
import com.assetmanagement.repository.AllocationRepository;
import com.assetmanagement.repository.AssetRepository;
import com.assetmanagement.repository.EmployeeRepository;
import com.assetmanagement.repository.TicketRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final EmployeeRepository employeeRepository;
    private final AssetRepository assetRepository;
    private final AllocationRepository allocationRepository;
    private final TicketRepository ticketRepository;

    public DashboardController(EmployeeRepository employeeRepository,
            AssetRepository assetRepository,
            AllocationRepository allocationRepository,
            TicketRepository ticketRepository) {
        this.employeeRepository = employeeRepository;
        this.assetRepository = assetRepository;
        this.allocationRepository = allocationRepository;
        this.ticketRepository = ticketRepository;
    }

    @GetMapping("/counts")
    public ResponseEntity<DashboardCountsResponse> getCounts() {
        DashboardCountsResponse response = new DashboardCountsResponse();
        response.setTotalEmployees(employeeRepository.count());
        response.setTotalAssets(assetRepository.count());

        long availableAssets = assetRepository.findByAssetStatus("AVAILABLE").size();
        long lostAssets = assetRepository.findByAssetStatus("LOST").size();
        long overdueAssets = allocationRepository.findByReturnDeadlineBeforeAndReturnedDateIsNull(LocalDate.now()).size();
        long assignedAssets = allocationRepository.findAll().stream()
                .filter(a -> a.getReturnedDate() == null)
                .filter(a -> a.getAsset() != null)
                .filter(a -> !"LOST".equalsIgnoreCase(a.getAsset().getAssetStatus()))
                .count();

        response.setAvailableAssets(availableAssets);
        response.setLostAssets(lostAssets);
        response.setOverdueAssets(overdueAssets);
        response.setAssignedAssets(assignedAssets);
        response.setOpenTickets(ticketRepository.countByTicketStatusIn(List.of("PENDING", "UNDER_REPAIR", "UNDER_REVIEW")));

        return ResponseEntity.ok(response);
    }
}
