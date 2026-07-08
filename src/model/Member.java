package model;

import java.util.UUID;

public abstract class Member {
    private final String id;
    private String name;
    private String phone;
    private String email;
    private String joinDate;

    public Member(String name, String phone, String email, String joinDate) {
        this.id = UUID.randomUUID().toString();
        setName(name);
        setPhone(phone);
        setEmail(email);
        setJoinDate(joinDate);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone cannot be empty.");
        }
        this.phone = phone.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be empty.");
        }
        this.email = email.trim();
    }

    public String getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(String joinDate) {
        if (joinDate == null || joinDate.trim().isEmpty()) {
            throw new IllegalArgumentException("Join date cannot be empty.");
        }
        this.joinDate = joinDate.trim();
    }

    public abstract double calculateMembershipFee(double basePrice);
}