package com.assetmanagement.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "asset_allocation")
public class AssetAllocation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "allocation_id")
    private Long allocationId;

    @ManyToOne
    @JoinColumn(name = "emp_id")
    private Employee employee;

    @ManyToOne
    @JoinColumn(name = "asset_id")
    private Asset asset;

    @Column(name = "allocated_date")
    private LocalDate allocatedDate;

    @Column(name = "return_deadline")
    private LocalDate returnDeadline;

    @Column(name = "returned_date")
    private LocalDate returnedDate;

    @Column(name = "allocation_status")
    private String allocationStatus;

    @Column(name = "return_request_status")
    private String returnRequestStatus;

    @Column(name = "return_status")
    private String returnStatus;

    @Column(name = "return_remarks", columnDefinition = "TEXT")
    private String returnRemarks;

    @Column(name = "damage_notes", columnDefinition = "TEXT")
    private String damageNotes;

    @Column(name = "missing_accessories", columnDefinition = "TEXT")
    private String missingAccessories;

    @Column(name = "extension_status")
    private String extensionStatus;

    @Column(name = "extension_reason", columnDefinition = "TEXT")
    private String extensionReason;

    @Column(name = "requested_return_deadline")
    private LocalDate requestedReturnDeadline;

    public Long getAllocationId() {
        return allocationId;
    }

    public void setAllocationId(Long allocationId) {
        this.allocationId = allocationId;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public Asset getAsset() {
        return asset;
    }

    public void setAsset(Asset asset) {
        this.asset = asset;
    }

    public LocalDate getAllocatedDate() {
        return allocatedDate;
    }

    public void setAllocatedDate(LocalDate allocatedDate) {
        this.allocatedDate = allocatedDate;
    }

    public LocalDate getReturnDeadline() {
        return returnDeadline;
    }

    public void setReturnDeadline(LocalDate returnDeadline) {
        this.returnDeadline = returnDeadline;
    }

    public LocalDate getReturnedDate() {
        return returnedDate;
    }

    public void setReturnedDate(LocalDate returnedDate) {
        this.returnedDate = returnedDate;
    }

    public String getAllocationStatus() {
        return allocationStatus;
    }

    public void setAllocationStatus(String allocationStatus) {
        this.allocationStatus = allocationStatus;
    }

    public String getReturnRequestStatus() {
        return returnRequestStatus;
    }

    public void setReturnRequestStatus(String returnRequestStatus) {
        this.returnRequestStatus = returnRequestStatus;
    }

    public String getReturnStatus() {
        return returnStatus;
    }

    public void setReturnStatus(String returnStatus) {
        this.returnStatus = returnStatus;
    }

    public String getReturnRemarks() {
        return returnRemarks;
    }

    public void setReturnRemarks(String returnRemarks) {
        this.returnRemarks = returnRemarks;
    }

    public String getDamageNotes() {
        return damageNotes;
    }

    public void setDamageNotes(String damageNotes) {
        this.damageNotes = damageNotes;
    }

    public String getMissingAccessories() {
        return missingAccessories;
    }

    public void setMissingAccessories(String missingAccessories) {
        this.missingAccessories = missingAccessories;
    }

    public String getExtensionStatus() {
        return extensionStatus;
    }

    public void setExtensionStatus(String extensionStatus) {
        this.extensionStatus = extensionStatus;
    }

    public String getExtensionReason() {
        return extensionReason;
    }

    public void setExtensionReason(String extensionReason) {
        this.extensionReason = extensionReason;
    }

    public LocalDate getRequestedReturnDeadline() {
        return requestedReturnDeadline;
    }

    public void setRequestedReturnDeadline(LocalDate requestedReturnDeadline) {
        this.requestedReturnDeadline = requestedReturnDeadline;
    }
}
