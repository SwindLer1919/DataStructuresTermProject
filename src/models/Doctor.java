package models;

import java.util.LinkedList;
import java.util.Queue;

public class Doctor {
    private String id;
    private String name;
    private String department;

    // Queue for patients waiting for this doctor
    private Queue<Patient> appointmentQueue;

    public Doctor(String id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.appointmentQueue = new LinkedList<>();
    }

    // --- GETTERS REQUIRED BY DASHBOARD CONTROLLER ---

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public Queue<Patient> getAppointmentQueue() {
        return appointmentQueue;
    }

    @Override
    public String toString() {
        return name + " (" + department + ")";
    }
}