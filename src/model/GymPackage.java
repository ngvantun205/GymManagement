package model;

import java.util.UUID;

public class GymPackage {
    private String id;
    private String name;
    private int durationMonths;
    private double price;

    public GymPackage(String id, String name, int durationMonths, double price) {
        setId(id);
        setName(name);
        setDurationMonths(durationMonths);
        setPrice(price);
    }

    public void setId(String id){
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Package ID cannot be empty.");
        }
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
            throw new IllegalArgumentException("Package name cannot be empty.");
        }
        this.name = name.trim();
    }

    public int getDurationMonths() {
        return durationMonths;
    }

    public void setDurationMonths(int durationMonths) {
        if (durationMonths <= 0) {
            throw new IllegalArgumentException("Duration must be greater than 0.");
        }
        this.durationMonths = durationMonths;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.price = price;
    }
}