package model;

import java.time.LocalDate;
import java.util.UUID;

public class MembershipCard {
    private final String id;
    private String memberId;
    private String packageId;
    private LocalDate startDate;
    private LocalDate endDate;
    private boolean isActive;

    public MembershipCard(String memberId, String packageId, LocalDate startDate, LocalDate endDate) {
        this.id = UUID.randomUUID().toString();
        setMemberId(memberId);
        setPackageId(packageId);
        setStartDate(startDate);
        setEndDate(endDate);
        this.isActive = true;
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

    public void setActive(boolean active) {
        isActive = active;
    }
    public String getStatus(){
        if(this.isActive) return "Đã kích hoạt";
        else return "Chưa kích hoạt";
    }
}