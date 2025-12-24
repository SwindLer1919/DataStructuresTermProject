package models;

import structures.MyLinkedList;

// Represents a patient in the hospital.
// Implements Comparable so I can use it in the PriorityQueue (ER Triage).
public class Patient implements Comparable<Patient> {
    private String id;
    private String name;
    private String surname;
    private int age;
    private int severityLevel; // 1 to 10 (10 is most critical)
    private MyLinkedList<Visit> medicalHistory; // REQUIRED: Using my custom LinkedList

    public Patient(String id, String name, String surname, int age) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.severityLevel = 0; // Default: Not an emergency
        this.medicalHistory = new MyLinkedList<>();
    }

    public void addVisit(Visit visit) {
        medicalHistory.add(visit);
    }

    // Logic for PriorityQueue:
    // Usually MinHeap puts the smallest number first.
    // But I want the HIGHEST severity (e.g., 10) to come out first.
    // So I reversed the comparison here.
    @Override
    public int compareTo(Patient other) {
        return Integer.compare(other.severityLevel, this.severityLevel);
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getSurname() { return surname; }
    public int getSeverityLevel() { return severityLevel; }
    public void setSeverityLevel(int level) { this.severityLevel = level; }
    public MyLinkedList<Visit> getMedicalHistory() { return medicalHistory; }

    @Override
    public String toString() {
        return id + " - " + name + " " + surname + " (Urgency: " + severityLevel + ")";
    }
}