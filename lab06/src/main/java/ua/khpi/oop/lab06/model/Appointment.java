package ua.khpi.oop.lab06.model;
import java.time.LocalDateTime;

public abstract class Appointment {
    protected final String patientName;
    protected final String doctorName;
    protected LocalDateTime time;

    public Appointment(String patientName, String doctorName, LocalDateTime time){
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.time = time;
    }

    public void reassign(LocalDateTime newtime) { time = newtime; }
    public abstract String description();
}
