package models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Simple class to keep track of a single visit.
// I didn't use any complex structure here, just fields.
public class Visit {
    private LocalDateTime visitDate;
    private String doctorName;
    private String diagnosis;
    private String notes;

    public Visit(String doctorName, String diagnosis, String notes) {
        this.visitDate = LocalDateTime.now(); // Auto-set the current time
        this.doctorName = doctorName;
        this.diagnosis = diagnosis;
        this.notes = notes;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return "[" + visitDate.format(formatter) + "] Dr. " + doctorName + " - " + diagnosis;
    }
}