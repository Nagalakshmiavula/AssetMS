package com.assetmanagement.dto;

import java.time.LocalDate;

public class AssignmentRequest {
    private String assetInputId;
    private Long assetId;
    private Long employeeId;
    private LocalDate assignedDate;
    private LocalDate returnDeadline;

    public String getAssetInputId() {
        return assetInputId;
    }

    public void setAssetInputId(String assetInputId) {
        this.assetInputId = assetInputId;
    }

    public Long getAssetId() {
        return assetId;
    }

    public void setAssetId(Long assetId) {
        this.assetId = assetId;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public LocalDate getAssignedDate() {
        return assignedDate;
    }

    public void setAssignedDate(LocalDate assignedDate) {
        this.assignedDate = assignedDate;
    }

    public LocalDate getReturnDeadline() {
        return returnDeadline;
    }

    public void setReturnDeadline(LocalDate returnDeadline) {
        this.returnDeadline = returnDeadline;
    }
}
