package model;

import java.time.LocalDate;
import java.util.UUID;

public class MembershipCard {
    private String id;
    private String memberId;
    private String packageId;
    private LocalDate startDate;
    private LocalDate endDate;
    private boolean isActive;

    public MembershipCard(String id, String memberId, String packageId, LocalDate startDate, LocalDate endDate, boolean isActive) {
        setId(id);
        setMemberId(memberId);
        setPackageId(packageId);
        setStartDate(startDate);
        setEndDate(endDate);
        setIsActive(isActive);
    }

    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID cannot be empty.");
        }
        this.id = id;
    }
    public String getId() {
        return id;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        if (memberId == null || memberId.trim().isEmpty()) {
            throw new IllegalArgumentException("Member ID cannot be empty.");
        }
        this.memberId = memberId.trim();
    }

    public String getPackageId() {
        return packageId;
    }

    public void setPackageId(String packageId) {
        if (packageId == null || packageId.trim().isEmpty()) {
            throw new IllegalArgumentException("Package ID cannot be empty.");
        }
        this.packageId = packageId.trim();
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        if (startDate == null || startDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Start date cannot be empty.");
        }
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        if (endDate == null || endDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("End date cannot be empty.");
        }
        this.endDate = endDate;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {this.isActive = isActive;}

    public boolean getIsActive() {return this.isActive;}

    public String getStatus(){
        if(this.isActive) return "Đã kích hoạt";
        else return "Chưa kích hoạt";
    }
}