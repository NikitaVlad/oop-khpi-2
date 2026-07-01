package ua.khpi.oop.lab10.model;

import java.time.LocalDateTime;

public class Visit {
    private final Patient patient;
    private final LocalDateTime time;
    private final Prescription prescription;

    public Visit(Patient patient, LocalDateTime time, Prescription prescription){
        this.patient = patient;
        this.time = time;
        this.prescription = prescription;
    }

    public Patient getPatient(){ return patient; }
    public LocalDateTime getTime(){ return time; }
    public Prescription getPrescription(){ return prescription; }
    @Override
    public String toString(){
        return "Visit " + patient + " at " + time + ", prescription " + prescription;
    }
}
