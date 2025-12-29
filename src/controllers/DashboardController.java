package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import main.HospitalSystem;
import main.Main;
import models.Doctor;
import models.Patient;
// import models.Visit; // Ensure Visit model is imported if used explicitly

public class DashboardController {

    // --- TAB 1: Registration UI Elements ---
    @FXML private TextField nameField;
    @FXML private TextField surnameField;
    @FXML private TextField severityField;

    // Dropdown for selecting the department (Updated Feature)
    @FXML private ComboBox<String> departmentBox;

    @FXML private TextArea logArea;

    // --- TAB 2: Directory UI Elements ---
    @FXML private TextArea directoryArea;

    // --- TAB 3: Search UI Elements ---
    @FXML private TextField searchField;
    @FXML private TextArea searchResultArea;

    /**
     * Initializes the controller class. This method is automatically called
     * after the fxml file has been loaded.
     */
    @FXML
    public void initialize() {
        log("System Initialized. Student ID: " + HospitalSystem.STUDENT_ID);
        log("15 Random Patients loaded into the system.");

        // Populate the Department ComboBox with available departments
        departmentBox.getItems().addAll(
                "Cardiology",
                "Neurology",
                "Orthopedics",
                "Pediatrics",
                "General Surgery",
                "ENT" // Ear, Nose, Throat
        );

        refreshDirectory(); // Show doctor lists and queues on startup
    }

    // --- FEATURE 1: PATIENT REGISTRATION & ER ---

    @FXML
    private void handleRegister() {
        try {
            String name = nameField.getText();
            String surname = surnameField.getText();
            String severityText = severityField.getText();
            String selectedDept = departmentBox.getValue(); // Get selected department

            // Validation: Check if required fields are empty
            if (name.isEmpty() || surname.isEmpty() || severityText.isEmpty()) {
                showAlert("Error", "All fields are required (Name, Surname, Severity)!");
                return;
            }

            int severity = Integer.parseInt(severityText);

            // Validation: Severity range check
            if (severity < 1 || severity > 10) {
                showAlert("Error", "Severity must be between 1 and 10.");
                return;
            }

            // Logic: If NOT an emergency (Severity < 7), a department must be selected.
            if (severity < 7 && selectedDept == null) {
                showAlert("Error", "Please select a department for a standard appointment.");
                return;
            }

            // Generate a simple ID based on current time
            String id = "P" + (System.currentTimeMillis() % 100000);
            Patient newPatient = new Patient(id, name, surname, 30); // Default age 30 for demo
            newPatient.setSeverityLevel(severity);

            // 1. Register Patient to the Global Hash Table (Database)
            Main.hospitalSystem.registrationManager.registerPatient(newPatient);

            // 2. Assign to the correct Queue (ER Priority Queue vs. Doctor FIFO Queue)
            if (severity >= 7) {
                // EMERGENCY CASE: Ignore department, send directly to ER Heap
                Main.hospitalSystem.erManager.addPatient(newPatient);
                log("REGISTERED (URGENT): " + name + " -> Sent to ER Triage (Severity: " + severity + ")");
            } else {
                // STANDARD CASE: Find a doctor in the selected department
                Doctor assignedDoc = findDoctorByDepartment(selectedDept);

                if (assignedDoc != null) {
                    // Add patient to the doctor's waiting queue
                    Main.hospitalSystem.appointmentManager.bookAppointment(assignedDoc, newPatient);
                    log("REGISTERED: " + name + " -> Appointment booked with Dr. " + assignedDoc.getName() + " (" + selectedDept + ")");
                } else {
                    showAlert("Error", "No doctor found in the " + selectedDept + " department.");
                    return; // Stop execution if no doctor is found
                }
            }

            // 3. Reset UI fields for the next entry
            nameField.clear();
            surnameField.clear();
            severityField.clear();
            departmentBox.getSelectionModel().clearSelection();
            refreshDirectory(); // Update the directory view

        } catch (NumberFormatException e) {
            showAlert("Error", "Severity must be a valid number!");
        }
    }

    /**
     * Helper method to find the first available doctor in a given department.
     */
    private Doctor findDoctorByDepartment(String deptName) {
        for (Doctor doc : Main.hospitalSystem.appointmentManager.getAllDoctors()) {
            if (doc.getDepartment().equalsIgnoreCase(deptName)) {
                return doc;
            }
        }
        return null; // Return null if no doctor is found
    }

    @FXML
    private void handleTreatER() {
        if (Main.hospitalSystem.erManager.isEmpty()) {
            showAlert("Info", "ER is empty! No critical patients to treat.");
        } else {
            // Poll the highest priority patient from the Heap
            Patient p = Main.hospitalSystem.erManager.treatNextPatient();
            log("TREATED (ER): " + p.getName() + " (Severity: " + p.getSeverityLevel() + ")");
            refreshDirectory();
        }
    }

    // --- FEATURE 2: DIRECTORY & QUEUES ---

    @FXML
    private void refreshDirectory() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== HOSPITAL DIRECTORY & LIVE QUEUES ===\n\n");

        // Display Emergency Room Status
        sb.append("[ EMERGENCY ROOM ]\n");
        if (Main.hospitalSystem.erManager.isEmpty()) {
            sb.append("  Status: Empty\n");
        } else {
            // Peek at the highest priority patient
            sb.append("  Status: " + Main.hospitalSystem.erManager.peekNextPatient().getName() + " is next.\n");
            sb.append("  (Priority Queue Active)\n");
        }
        sb.append("--------------------------------------------------\n");

        // Display Departments and Doctor Queues
        for (Doctor doc : Main.hospitalSystem.appointmentManager.getAllDoctors()) {
            sb.append("DEPARTMENT: " + doc.getDepartment() + "\n");
            sb.append("  DOCTOR: " + doc.getName() + " (ID: " + doc.getId() + ")\n");

            if (doc.getAppointmentQueue().isEmpty()) {
                sb.append("  QUEUE: [Empty]\n");
            } else {
                sb.append("  QUEUE: " + doc.getAppointmentQueue().size() + " patients waiting.\n");
            }
            sb.append("\n");
        }

        directoryArea.setText(sb.toString());
    }

    // --- FEATURE 3: SEARCH & ANALYTICS ---

    @FXML
    private void handleSearch() {
        String query = searchField.getText().trim();
        if (query.isEmpty()) return;

        // Search logic using Hash Table (Instant lookup)
        Patient found = Main.hospitalSystem.registrationManager.findPatientById(query);

        if (found != null) {
            StringBuilder info = new StringBuilder();
            info.append("--- PATIENT RECORD FOUND ---\n");
            info.append("ID:       ").append(found.getId()).append("\n");
            info.append("Name:     ").append(found.getName()).append(" ").append(found.getSurname()).append("\n");
            info.append("Age:      ").append(found.getAge()).append("\n");
            info.append("Severity: ").append(found.getSeverityLevel()).append("\n");

            // --- LINKED LIST HISTORY DISPLAY ---
            info.append("\n[ MEDICAL HISTORY (Linked List) ]\n");

            // Check if history is empty or null
            if (found.getVisitHistory() == null || found.getVisitHistory().isEmpty()) {
                info.append("No previous visits recorded.\n");
            } else {
                // Relies on the toString() method of your custom LinkedList class
                info.append(found.getVisitHistory().toString());
            }

            searchResultArea.setText(info.toString());
        } else {
            searchResultArea.setText("No patient found with ID: " + query);
        }
    }

    // --- FEATURE 4: UNDO & UPDATES ---

    @FXML
    private void handleUndo() {
        // Delegates to UndoManager (Stack implementation)
        boolean success = Main.hospitalSystem.undoManager.undo();
        if (success) {
            log("ACTION UNDONE: Last operation reverted successfully.");
            refreshDirectory();
        } else {
            showAlert("Undo Failed", "Nothing to undo or stack is empty.");
        }
    }

    // --- Utility Methods ---

    private void log(String msg) {
        logArea.appendText(msg + "\n");
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}