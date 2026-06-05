package com.assetmanagement.service;

import com.assetmanagement.dto.EmployeeDetailsResponse;
import com.assetmanagement.entity.AssetAllocation;
import com.assetmanagement.entity.Employee;
import com.assetmanagement.entity.Ticket;
import com.assetmanagement.repository.AllocationRepository;
import com.assetmanagement.repository.EmployeeRepository;
import com.assetmanagement.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final AllocationRepository allocationRepository;
    private final TicketRepository ticketRepository;

    public EmployeeService(EmployeeRepository employeeRepository,
            AllocationRepository allocationRepository,
            TicketRepository ticketRepository) {
        this.employeeRepository = employeeRepository;
        this.allocationRepository = allocationRepository;
        this.ticketRepository = ticketRepository;
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public String deleteEmployee(Long id) {
        Optional<Employee> optionalEmployee = employeeRepository.findById(id);
        if (optionalEmployee.isEmpty()) {
            return "Employee not found";
        }

        boolean hasAssignedAssets = allocationRepository.existsByEmployeeEmpIdAndReturnedDateIsNull(id);
        if (hasAssignedAssets) {
            return "Employee still has assigned assets";
        }

        employeeRepository.deleteById(id);
        return "Employee deleted";
    }

    public EmployeeDetailsResponse getEmployeeDetails(Long id) {
        Optional<Employee> optionalEmployee = employeeRepository.findById(id);
        if (optionalEmployee.isEmpty()) {
            return null;
        }

        List<AssetAllocation> history = allocationRepository.findByEmployeeEmpIdOrderByAllocatedDateDesc(id);
        List<AssetAllocation> assigned = history.stream()
                .filter(a -> a.getReturnedDate() == null)
                .collect(Collectors.toList());
        List<AssetAllocation> returned = history.stream()
                .filter(a -> a.getReturnedDate() != null)
                .collect(Collectors.toList());
        List<Ticket> tickets = ticketRepository.findByEmployeeEmpId(id);

        EmployeeDetailsResponse response = new EmployeeDetailsResponse();
        response.setEmployee(optionalEmployee.get());
        response.setAssignedAssets(assigned);
        response.setAssetHistory(history);
        response.setReturnHistory(returned);
        response.setTicketHistory(tickets);
        return response;
    }
}
