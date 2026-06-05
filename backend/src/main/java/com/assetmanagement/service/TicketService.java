package com.assetmanagement.service;

import com.assetmanagement.dto.TicketRequest;
import com.assetmanagement.entity.Asset;
import com.assetmanagement.entity.Employee;
import com.assetmanagement.entity.Ticket;
import com.assetmanagement.repository.AssetRepository;
import com.assetmanagement.repository.EmployeeRepository;
import com.assetmanagement.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final EmployeeRepository employeeRepository;
    private final AssetRepository assetRepository;
    private final AllocationService allocationService;

    public TicketService(TicketRepository ticketRepository,
            EmployeeRepository employeeRepository,
            AssetRepository assetRepository,
            AllocationService allocationService) {
        this.ticketRepository = ticketRepository;
        this.employeeRepository = employeeRepository;
        this.assetRepository = assetRepository;
        this.allocationService = allocationService;
    }

    public String createTicket(TicketRequest request) {
        Optional<Employee> optionalEmployee = employeeRepository.findById(request.getEmployeeId());
        Optional<Asset> optionalAsset = assetRepository.findById(request.getAssetId());

        if (optionalEmployee.isEmpty()) {
            return "Employee not found";
        }
        if (optionalAsset.isEmpty()) {
            return "Asset not found";
        }

        Ticket ticket = new Ticket();
        ticket.setEmployee(optionalEmployee.get());
        ticket.setAsset(optionalAsset.get());
        String issueType = request.getIssueType() == null ? "DAMAGED" : request.getIssueType().toUpperCase();
        if (!"DAMAGED".equals(issueType) && !"LOST".equals(issueType)) {
            return "Invalid issue type";
        }

        ticket.setIssueType(issueType);
        ticket.setIssueDescription(request.getIssueDescription());
        ticket.setTicketStatus("PENDING");
        ticket.setCreatedDate(LocalDate.now());

        ticketRepository.save(ticket);

        Asset asset = optionalAsset.get();
        if ("DAMAGED".equals(issueType)) {
            asset.setAssetStatus("DAMAGED");
        }
        assetRepository.save(asset);

        return "Ticket created";
    }

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    public String updateTicketStatus(Long ticketId, String status) {
        Optional<Ticket> optionalTicket = ticketRepository.findById(ticketId);
        if (optionalTicket.isEmpty()) {
            return "Ticket not found";
        }

        if (status == null || status.isBlank()) {
            return "Ticket status is required";
        }

        Ticket ticket = optionalTicket.get();
        String normalizedStatus = status.toUpperCase();
        ticket.setTicketStatus(normalizedStatus);
        ticketRepository.save(ticket);

        Asset asset = ticket.getAsset();
        if ("DAMAGED".equalsIgnoreCase(ticket.getIssueType())) {
            if ("UNDER_REPAIR".equalsIgnoreCase(normalizedStatus)) {
                asset.setAssetStatus("UNDER_REPAIR");
                assetRepository.save(asset);
            } else if ("RESOLVED".equalsIgnoreCase(normalizedStatus) || "CLOSED".equalsIgnoreCase(normalizedStatus)) {
                asset.setAssetStatus("AVAILABLE");
                assetRepository.save(asset);
            }
        }

        if ("LOST".equalsIgnoreCase(ticket.getIssueType()) && "CLOSED".equalsIgnoreCase(normalizedStatus)) {
            allocationService.markAssetAsLost(asset.getAssetId());
            asset.setAssetStatus("LOST");
            assetRepository.save(asset);
        }

        return "Ticket status updated";
    }
}
