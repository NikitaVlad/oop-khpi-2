package ua.khpi.oop.lab06.model;
import java.time.LocalDateTime;

public class ConsultationAppointment extends Appointment{
    private final String topic;

    public ConsultationAppointment(String patientName, String doctorName, LocalDateTime time, String topic) {
        super(patientName, doctorName, time);
        this.topic = topic;
    }

    @Override
    public String description(){
        return String.format("Appointment: Consultation, topic: %s, time: %s, patient: %s, doctor: %s"
                , topic, time, patientName, doctorName);
    }
}
