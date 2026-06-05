package com.assetmanagement.dto;

import com.assetmanagement.entity.AssetAllocation;
import com.assetmanagement.entity.Employee;
import com.assetmanagement.entity.Ticket;

import java.util.List;

public class EmployeeDetailsResponse {
    private Employee employee;
    private List<AssetAllocation> assignedAssets;
    private List<AssetAllocation> assetHistory;
    private List<AssetAllocation> returnHistory;
    private List<Ticket> ticketHistory;

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public List<AssetAllocation> getAssignedAssets() {
        return assignedAssets;
    }

    public void setAssignedAssets(List<AssetAllocation> assignedAssets) {
        this.assignedAssets = assignedAssets;
    }

    public List<AssetAllocation> getAssetHistory() {
        return assetHistory;
    }

    public void setAssetHistory(List<AssetAllocation> assetHistory) {
        this.assetHistory = assetHistory;
    }

    public List<AssetAllocation> getReturnHistory() {
        return returnHistory;
    }

    public void setReturnHistory(List<AssetAllocation> returnHistory) {
        this.returnHistory = returnHistory;
    }

    public List<Ticket> getTicketHistory() {
        return ticketHistory;
    }

    public void setTicketHistory(List<Ticket> ticketHistory) {
        this.ticketHistory = ticketHistory;
    }
}
