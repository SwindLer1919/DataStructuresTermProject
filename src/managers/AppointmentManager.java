package managers;

import models.Doctor;
import models.Patient;
import main.HospitalSystem;
import java.util.List;

public class AppointmentManager {

    public void bookAppointment(Doctor doctor, Patient patient) {
        if (doctor != null) {
            doctor.getAppointmentQueue().add(patient);
            System.out.println("Appointment: " + patient.getName() + " added to " + doctor.getName() + "'s line.");
        } else {
            System.err.println("Error: Doctor cannot be null.");
        }
    }

    public void cancelAppointment(Doctor doctor, Patient patient) {
        if (doctor != null && !doctor.getAppointmentQueue().isEmpty()) {
            doctor.getAppointmentQueue().remove(patient);
            System.out.println("Appointment Canceled: " + patient.getName() + " removed from " + doctor.getName() + "'s line.");
        }
    }

    /**
     * Retrieves the list of all active doctors.
     * Required for the Dashboard Directory tab.
     */
    public List<Doctor> getAllDoctors() {
        return HospitalSystem.activeDoctors;
    }
}