package model;

import java.time.LocalDate;

public class NormalMember extends Member {

    public NormalMember(String id, String name, String phone, String email, LocalDate joinDate) {
        super(id, name, phone, email, joinDate);
    }

    @Override
    public double calculateMembershipFee(double basePrice) {
        return basePrice;
    }
}