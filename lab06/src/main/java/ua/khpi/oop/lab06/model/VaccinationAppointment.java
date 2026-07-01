package ua.khpi.oop.lab06.model;
import java.time.LocalDateTime;

public class VaccinationAppointment extends Appointment{
    private final String vaccine;

    public VaccinationAppointment(String patientName, String doctorName, LocalDateTime time, String vaccine) {
        super(patientName, doctorName, time);
        this.vaccine = vaccine;
    }

    @Override
    public String description(){
        return String.format("Appointment: Vaccination, vaccine: %s, time: %s, patient: %s, doctor: %s"
                , vaccine, time, patientName, doctorName);
    }
}