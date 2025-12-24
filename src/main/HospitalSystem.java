package main;

import managers.AppointmentManager;
import managers.ERManager;
import managers.RegistrationManager;
import managers.UndoManager;
import models.Doctor;
import models.Patient;

import java.util.ArrayList;
import java.util.Random;

public class HospitalSystem {

    // UNIQUE ID INTEGRATION:
    // Using MY Student ID as a seed for Random number generation.
    // This ensures that the "random" data is unique to MY project submission.
    public static final long STUDENT_ID = 230316070L; // 'L' indicates Long type

    public RegistrationManager registrationManager;
    public ERManager erManager;
    public AppointmentManager appointmentManager;
    public UndoManager undoManager;

    // Data pool for random generation
    private final String[] NAMES = {
            "Ahmet", "Mehmet", "Ayse", "Fatma", "Mustafa", "Zeynep", "Emre", "Selin"};

    private final String[] SURNAMES = {
            "Yilmaz", "Kaya", "Demir", "Sahin", "Celik", "Yildiz", "Arslan", "Ozturk"};

    public HospitalSystem() {
        this.registrationManager = new RegistrationManager();
        this.erManager = new ERManager();
        this.appointmentManager = new AppointmentManager();
        this.undoManager = new UndoManager();

        initializeSystem();
    }

    private void initializeSystem() {
        System.out.println("Initializing Hospital System with Student ID: " + STUDENT_ID);

        // 1. Initialize Doctors with different departments
        ArrayList<Doctor> activeDoctors = new ArrayList<>();
        activeDoctors.add(new Doctor("D101", "Dr. Ali Veli", "Cardiology"));
        activeDoctors.add(new Doctor("D102", "Dr. Ayse Yilmaz", "Neurology"));
        activeDoctors.add(new Doctor("D103", "Dr. Mehmet Oz", "Orthopedics"));
        activeDoctors.add(new Doctor("D104", "Dr. Zeynep Kaya", "Pediatrics"));
        activeDoctors.add(new Doctor("D105", "Dr. Can Demir", "General Surgery"));
        activeDoctors.add(new Doctor("D106", "Dr. Elif Sahin", "ENT"));

        // 2. Generate Random Patients using Student ID as Seed
        Random random = new Random(STUDENT_ID);

        // Generating initial patients for the simulation
        for (int i = 0; i < 15; i++) {
            String id = "P" + (1000 + i);
            String name = NAMES[random.nextInt(NAMES.length)];
            String surname = SURNAMES[random.nextInt(SURNAMES.length)];
            int age = 18 + random.nextInt(70);

            Patient p = new Patient(id, name, surname, age);

            // Set severity (1-10)
            int severity = 1 + random.nextInt(10);
            p.setSeverityLevel(severity);

            // Register patient to the central system
            registrationManager.registerPatient(p);

            // Triage Logic: Determine where the patient goes
            if (severity > 7) {
                // Critical patients go to Emergency Room
                erManager.addPatient(p);
            } else {
                // Standard patients go to a Doctor's Queue
                Doctor selectedDoctor = activeDoctors.get(random.nextInt(activeDoctors.size()));
                appointmentManager.bookAppointment(selectedDoctor, p);
            }
        }
    }
}