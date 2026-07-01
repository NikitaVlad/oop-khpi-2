package ua.khpi.oop.lab11.demo;

import ua.khpi.oop.lab11.model.*;
import ua.khpi.oop.lab11.service.MedicalRegistry;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args){
        MedicalRegistry medicalRegistry = new MedicalRegistry();

        Patient patient1 = new Patient("patient1");
        Patient patient2 = new Patient("patient2");
        Patient patient3 = new Patient("patient3");
        Prescription prescription1 = new Prescription("Something", "500mg per day");
        Prescription prescription2 = new Prescription("Something", "250mg 3 times a day");
        Prescription prescription3 = new Prescription("Something", "125mg per day");
        Visit visit1 = new Visit("A1", patient1,
                LocalDateTime.of(2026, 6, 25, 9, 0, 0), prescription1);
        Visit visit2 = new Visit("A2", patient2,
                LocalDateTime.of(2026, 6, 25, 12, 0, 0), prescription2);
        Visit visit3 = new Visit("A3", patient3,
                LocalDateTime.of(2026, 6, 25, 15, 0, 0), prescription3);
        Visit visit4 = new Visit("A4", patient2,
                LocalDateTime.of(2026, 6, 26, 12, 0, 0), prescription1);


        System.out.println("Adding visits...");
        medicalRegistry.add(visit1);
        medicalRegistry.add(visit2);
        medicalRegistry.add(visit3);
        medicalRegistry.add(visit4);

        System.out.println("\nAll visits in order:");
        List<Visit> allVisits = medicalRegistry.getAllVisits();
        for(int i=0;i<allVisits.size();i++)
            System.out.println(i+1 + ": " + allVisits.get(i));
        System.out.println("Visits count: " + medicalRegistry.size());

        System.out.println("\nFind first visit with ID \"A2\"");
        System.out.println(medicalRegistry.findFirstByID("A2"));

        System.out.println("\nFind visits that happened on 25:06:2026");
        System.out.println(medicalRegistry.findByDate(
                LocalDate.of(2026, 6, 25)));

        System.out.println("\nFind visits with patient \"patient2\"");
        System.out.println(medicalRegistry.findByPatientName("patient2"));

        System.out.println("\nRemoving visit \"A2\"");
        System.out.println(medicalRegistry.remove("A2"));
        System.out.println("Visits count: " + medicalRegistry.size());
    }
}
