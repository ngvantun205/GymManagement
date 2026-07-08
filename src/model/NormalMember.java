package model;

public abstract class NormalMember extends Member {

    public NormalMember(String name, String phone, String email, String joinDate) {
        super(name, phone, email, joinDate);
    }

    @Override
    public double calculateMembershipFee(double basePrice) {
        return basePrice;
    }
}