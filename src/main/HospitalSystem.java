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

    // --- 1. STUDENT ID'S AND SEED CONFIGURATION ---

    public static final long STUDENT_ID_1 = 230316009L; // Berkay's ID
    public static final long STUDENT_ID_2 = 230316070L; // Emir's ID

    // The required variable: Holds the sum of both student numbers.
    public static final long STUDENT_ID = STUDENT_ID_1 + STUDENT_ID_2;

    // Random object (Encapsulated, managed only by this class)
    private static Random random;

    // Static Block: Configures the "Seed" with your combined ID as soon as the program starts
    static {
        System.out.println("Project Seed Configured (STUDENT_ID): " + STUDENT_ID);
        random = new Random(STUDENT_ID);
    }

    /**
     * Helper Method:
     * Generates a random integer within the specified range (min and max included).
     * Example: nextInt(1, 10) -> returns a number between 1 and 10.
     */
    public static int nextInt(int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("min cannot be greater than max");
        }
        return random.nextInt((max - min) + 1) + min;
    }
    // ---------------------------------------------------------

    // MANAGERS
    public RegistrationManager registrationManager;
    public ERManager erManager;
    public AppointmentManager appointmentManager;
    public UndoManager undoManager;

    // MASTER DATA
    public static ArrayList<Doctor> activeDoctors = new ArrayList<>();

    // Data pool for random generation
    private final String[] NAMES = {
            "Ahmet", "Mehmet", "Ayse", "Fatma", "Mustafa", "Zeynep", "Emre", "Selin",
            "Burak", "Elif", "Can", "Gamze", "Murat", "Esra", "Hakan", "Deniz"
    };

    private final String[] SURNAMES = {
            "Yilmaz", "Kaya", "Demir", "Sahin", "Celik", "Yildiz", "Arslan", "Ozturk",
            "Aydin", "Ozkan", "Koc", "Dogan", "Korkmaz", "Cetin", "Simsek"
    };

    public HospitalSystem() {
        this.registrationManager = new RegistrationManager();
        this.erManager = new ERManager();
        this.appointmentManager = new AppointmentManager();
        this.undoManager = new UndoManager();

        initializeSystem();
    }

    private void initializeSystem() {
        System.out.println("Initializing Hospital System...");

        // 1. Initialize Doctors
        activeDoctors.clear();
        activeDoctors.add(new Doctor("D101", "Ali Veli", "Cardiology"));
        activeDoctors.add(new Doctor("D102", "Ayse Yilmaz", "Neurology"));
        activeDoctors.add(new Doctor("D103", "Mehmet Oz", "Orthopedics"));
        activeDoctors.add(new Doctor("D104", "Zeynep Kaya", "Pediatrics"));
        activeDoctors.add(new Doctor("D105", "Can Demir", "General Surgery"));
        activeDoctors.add(new Doctor("D106", "Elif Sahin", "ENT"));

        // 2. Generate Random Patients using SHARED SEED (via nextInt method)
        for (int i = 0; i < 15; i++) {
            String id = "P" + (1000 + i);

            // Random selections are now made using the nextInt method above
            String name = NAMES[nextInt(0, NAMES.length - 1)];
            String surname = SURNAMES[nextInt(0, SURNAMES.length - 1)];
            int age = nextInt(18, 88); // Age between 18 and 88

            Patient p = new Patient(id, name, surname, age);

            // Set severity (1-10)
            int severity = nextInt(1, 10);
            p.setSeverityLevel(severity);

            // Register patient
            registrationManager.registerPatient(p);

            // Triage Logic
            if (severity > 7) {
                // Critical patients go to Emergency Room
                erManager.addPatient(p);
            } else {
                // Random doctor selection for standard patients
                int randomDoctorIndex = nextInt(0, activeDoctors.size() - 1);
                Doctor selectedDoctor = activeDoctors.get(randomDoctorIndex);
                appointmentManager.bookAppointment(selectedDoctor, p);
            }
        }
    }
}