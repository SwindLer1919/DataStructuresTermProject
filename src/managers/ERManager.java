package managers;

import models.Patient;
import structures.MyPriorityQueue;

public class ERManager {
    private MyPriorityQueue<Patient> triageQueue;

    public ERManager() {
        // Initializes the Priority Queue (MinHeap logic but customized for Severity)
        this.triageQueue = new MyPriorityQueue<>();
    }

    // Adds a patient to the ER queue based on severity
    public void addPatient(Patient p) {
        triageQueue.add(p);
        System.out.println("ER: Patient " + p.getName() + " added with severity " + p.getSeverityLevel());
    }

    // Treats the most critical patient
    public Patient treatNextPatient() {
        if (triageQueue.isEmpty()) {
            System.out.println("ER is empty. No patients to treat.");
            return null;
        }
        Patient p = triageQueue.poll();
        System.out.println("ER: Treating critical patient: " + p.getName());
        return p;
    }

    public boolean isEmpty() {
        return triageQueue.isEmpty();
    }
}