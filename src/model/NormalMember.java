package model;

public class NormalMember extends Member {
    public NormalMember(String id, String name, String phone, String email) {
        super(id, name, phone, email);
    }

    @Override
    public double calculateMembershipFee(double basePrice) {
        return basePrice;
    }
}