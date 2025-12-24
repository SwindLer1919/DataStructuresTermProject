package managers;

import models.Patient;
import structures.MyBST;
import structures.MyHashMap;

public class RegistrationManager {
    private MyHashMap<String, Patient> patientByIdMap; // Fast lookup by ID
    private MyBST<String> patientByNameTree;           // Sorted search by Name

    public RegistrationManager() {
        this.patientByIdMap = new MyHashMap<>();
        this.patientByNameTree = new MyBST<>(); // Assuming BST stores Strings (Names) for now
    }

    public void registerPatient(Patient p) {
        // Add to HashMap for O(1) access
        patientByIdMap.put(p.getId(), p);

        // Add to BST for sorted listing/searching
        // Note: For a real app, BST might need to store the Patient object itself,
        // but here we store names to demonstrate the structure requirement.
        patientByNameTree.insert(p.getName());

        System.out.println("Registered: " + p.toString());
    }

    public Patient findPatientById(String id) {
        return patientByIdMap.get(id);
    }

    // Simple verification if a name exists
    public boolean isPatientRegistered(String name) {
        return patientByNameTree.search(name);
    }
}