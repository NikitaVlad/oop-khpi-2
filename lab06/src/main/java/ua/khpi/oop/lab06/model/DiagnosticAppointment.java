package ua.khpi.oop.lab06.model;
import java.time.LocalDateTime;

public class DiagnosticAppointment extends Appointment{
    private final String procedure;

    public DiagnosticAppointment(String patientName, String doctorName, LocalDateTime time, String procedure) {
        super(patientName, doctorName, time);
        this.procedure = procedure;
    }

    @Override
    public String description(){
        return String.format("Appointment: Diagnostic, procedure: %s, time: %s, patient: %s, doctor: %s"
                , procedure, time, patientName, doctorName);
    }
}
