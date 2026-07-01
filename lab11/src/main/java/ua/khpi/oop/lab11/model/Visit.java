package ua.khpi.oop.lab11.model;

import java.time.LocalDateTime;

public class Visit {
    private final String id;
    private final Patient patient;
    private final LocalDateTime time;
    private final Prescription prescription;

    public Visit(String id, Patient patient, LocalDateTime time, Prescription prescription){
        this.id = id;
        this.patient = patient;
        this.time = time;
        this.prescription = prescription;
    }

    public String getId(){ return id; }
    public Patient getPatient(){ return patient; }
    public LocalDateTime getTime(){ return time; }
    public Prescription getPrescription(){ return prescription; }
    @Override
    public String toString(){
        return "Visit " + id + ", patient " + patient + " at " + time + ", prescription " + prescription;
    }
}
