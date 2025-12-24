package managers;

import models.Doctor;
import models.Patient;
import structures.MyLinkedList;

public class AppointmentManager {
    // Just a helper logic to manage queues

    public void bookAppointment(Doctor doctor, Patient patient) {
        if (doctor != null && patient != null) {
            doctor.addPatientToQueue(patient);
            System.out.println("Appointment: " + patient.getName() + " added to Dr. " + doctor.getName() + "'s line.");
        }
    }

    public Patient callNext(Doctor doctor) {
        if (doctor != null) {
            return doctor.callNextPatient();
        }
        return null;
    }
}