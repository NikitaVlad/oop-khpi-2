package ua.khpi.oop.lab06.demo;
import ua.khpi.oop.lab06.model.*;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args){
        Appointment[] schedule = new Appointment[] {
                new ConsultationAppointment("patient1", "doctor1", LocalDateTime.of(2026, 5, 24, 12, 0), "topic"),
                new DiagnosticAppointment("patient2", "doctor2", LocalDateTime.of(2026, 5, 26, 13, 30), "procedure"),
                new VaccinationAppointment("patient3", "doctor3", LocalDateTime.of(2026, 6, 1, 10, 45), "vaccine")
        };

        for (Appointment app : schedule) {
            System.out.println(app.description());
        }
    }
}
