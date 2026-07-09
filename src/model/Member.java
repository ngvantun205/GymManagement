package model;

import java.time.LocalDate;
import java.util.UUID;

public abstract class Member {
    private String id;
    private String name;
    private String phone;
    private String email;
    private LocalDate joinDate;

    public Member(String id, String name, String phone, String email, LocalDate joinDate) {
        setId(id);
        setName(name);
        setPhone(phone);
        setEmail(email);
        setJoinDate(joinDate);
    }
    public void setId(String id){
        this.id = id;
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

    public LocalDate getJoinDate() {
        return joinDate;
    }
    public void setJoinDate(LocalDate joinDate) {this.joinDate = joinDate;}

    public abstract double calculateMembershipFee(double basePrice);
}