package models;

// Simple class to represent a hospital department (e.g., Cardiology).
public class Department {
    private String name;

    public Department(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}