package model;

import java.time.LocalDate;

public class VipMember extends Member {
    private double discountRate;

    public VipMember(String id, String name, String phone, String email, LocalDate joinDate, double discountRate) {
        super(id, name, phone, email, joinDate);
        setDiscountRate(discountRate);
    }


    public double getDiscountRate() {
        return discountRate;
    }

    public void setDiscountRate(double discountRate) {
        if (discountRate < 0 || discountRate > 1) {
            throw new IllegalArgumentException("Discount rate must be between 0 and 1.");
        }
        this.discountRate = discountRate;
    }

    @Override
    public double calculateMembershipFee(double basePrice) {
        return basePrice * (1 - discountRate);
    }
}