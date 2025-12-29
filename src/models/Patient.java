package models;

import structures.MyLinkedList; // Kendi yazdığın Linked List sınıfını buraya import et
// import java.util.LinkedList; // Eğer Java'nın hazır listesini kullanıyorsan bunu aç

public class Patient implements Comparable<Patient> {
    private String id;
    private String name;
    private String surname;
    private int age;
    private int severityLevel; // Between 1-10 (For emergency)

    // --- NEW: Linked List for Medical History ---
    private MyLinkedList<Visit> visitHistory;

    public Patient(String id, String name, String surname, int age) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.severityLevel = 1; // Default

        // --- Initialize the Linked List ---
        this.visitHistory = new MyLinkedList<>();
    }

    // --- GETTER SETTER ---
    public String getId() { return id; }
    public String getName() { return name; }
    public String getSurname() { return surname; }
    public int getAge() { return age; }

    public int getSeverityLevel() { return severityLevel; }
    public void setSeverityLevel(int level) { this.severityLevel = level; }

    // --- NEW: History Methods ---

    // This is the method DashboardController is looking for
    public MyLinkedList<Visit> getVisitHistory() {
        return visitHistory;
    }

    // Helper to add a new visit record
    public void addVisit(Visit visit) {
        this.visitHistory.add(visit);
    }

    @Override
    public String toString() {
        return name + " " + surname + " (ID: " + id + ")";
    }

    // PriorityQueue Comparator (Based on Severity)
    @Override
    public int compareTo(Patient other) {
        // We use reverse ordering so that the larger value (more urgent) comes first
        return Integer.compare(other.severityLevel, this.severityLevel);
    }
}