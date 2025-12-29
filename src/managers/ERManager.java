package managers;

import models.Patient;
import structures.MyPriorityQueue;

public class ERManager {

    private MyPriorityQueue<Patient> erQueue;

    public ERManager() {
        // Initialize with a default capacity
        this.erQueue = new MyPriorityQueue<>(100);
    }

    public void addPatient(Patient p) {
        erQueue.add(p);
        System.out.println("ER: Patient " + p.getName() + " added with severity " + p.getSeverityLevel());
    }

    public Patient treatNextPatient() {
        if (!erQueue.isEmpty()) {
            return erQueue.poll();
        }
        return null;
    }

    // --- METHODS REQUIRED BY DASHBOARD CONTROLLER ---

    public boolean isEmpty() {
        return erQueue.isEmpty();
    }

    /**
     * View the next patient without removing them.
     * Required for the Dashboard status display.
     */
    public Patient peekNextPatient() {
        return erQueue.peek();
    }
}