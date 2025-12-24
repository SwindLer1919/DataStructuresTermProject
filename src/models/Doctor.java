package models;

import structures.MyQueue;

// Represents a doctor.
// Each doctor has their own waiting line (Queue).
public class Doctor {
    private String id;
    private String name;
    private String department;
    private MyQueue<Patient> waitingLine; // REQUIRED: Using my custom Queue

    public Doctor(String id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.waitingLine = new MyQueue<>();
    }

    // Add a patient to this doctor's line
    public void addPatientToQueue(Patient p) {
        waitingLine.enqueue(p);
    }

    // Call the next patient
    public Patient callNextPatient() {
        if (!waitingLine.isEmpty()) {
            return waitingLine.dequeue();
        }
        return null;
    }

    public MyQueue<Patient> getWaitingLine() {
        return waitingLine;
    }

    public String getName() { return name; }
    public String getId() { return id; }
    public String getDepartment() { return department; }

    @Override
    public String toString() {
        return "Dr. " + name + " (" + department + ")";
    }
}