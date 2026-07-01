package ua.khpi.oop.lab06.model;

import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppointmentTest {
    @Test
    void methodsTest() {
        Appointment[] appointments = new Appointment[] {
                new ConsultationAppointment("patient1", "doctor1", LocalDateTime.of(2026, 5, 24, 12, 0), "topic"),
                new DiagnosticAppointment("patient2", "doctor2", LocalDateTime.of(2026, 5, 26, 13, 30), "procedure"),
                new VaccinationAppointment("patient3", "doctor3", LocalDateTime.of(2026, 6, 1, 10, 45), "vaccine")
        };

        String[] messages = new String[] {
                "Appointment: Consultation, topic: topic, time: 2026-05-24T12:00, patient: patient1, doctor: doctor1",
                "Appointment: Diagnostic, procedure: procedure, time: 2026-05-26T13:30, patient: patient2, doctor: doctor2",
                "Appointment: Vaccination, vaccine: vaccine, time: 2026-06-01T10:45, patient: patient3, doctor: doctor3"
        };

        for(int i=0;i<3;i++) assertEquals(messages[i], appointments[i].description());

        appointments[0].reassign(LocalDateTime.of(2026, 5, 25, 12, 0));
        assertEquals("Appointment: Consultation, topic: topic, time: 2026-05-25T12:00, patient: patient1, doctor: doctor1",
                appointments[0].description());
    }
}
