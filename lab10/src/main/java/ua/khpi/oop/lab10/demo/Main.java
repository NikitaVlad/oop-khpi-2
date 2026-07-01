package ua.khpi.oop.lab10.demo;

import ua.khpi.oop.lab10.model.*;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args){
        MedicalRegister<Visit> medicalRegister = new MedicalRegister<>();

        Patient patient1 = new Patient("patient1");
        Patient patient2 = new Patient("patient2");
        Patient patient3 = new Patient("patient3");
        Prescription prescription1 = new Prescription("Something", "500mg per day");
        Prescription prescription2 = new Prescription("Something", "250mg 3 times a day");
        Prescription prescription3 = new Prescription("Something", "125mg per day");
        Visit visit1 = new Visit(patient1, LocalDateTime.now(), prescription1);
        Visit visit2 = new Visit(patient2, LocalDateTime.now().minusDays(1), prescription2);
        Visit visit3 = new Visit(patient3, LocalDateTime.now().minusDays(5), prescription3);

        System.out.println("Adding visits to medical register...\n");
        medicalRegister.add(visit1);
        medicalRegister.add(visit2);
        medicalRegister.add(visit3);

        System.out.printf("Medical register size: %d, capacity %d\n",
                medicalRegister.size(), medicalRegister.capacity());

        System.out.println("\nIterating through visits using iterator:");
        for(Visit visit : medicalRegister)
            System.out.println("- " + visit);

        System.out.println("\nRemoving visit at index 2:");
        System.out.println("Removed: " + medicalRegister.remove(2));

        System.out.println("\nVisits after removal:");
        for(Visit book : medicalRegister)
            System.out.println("- " + book);

        MedicalRegister<String> stringRegister = new MedicalRegister<>();
        stringRegister.add("First item");
        stringRegister.add("Second item");
        stringRegister.add("Third item");
        System.out.println("\nString register contents:");
        for(String item : stringRegister)
            System.out.println("- " + item);

        MedicalRegister<Integer> integerRegister = new MedicalRegister<>();
        for(int i = 1; i <= 5; i++)
            integerRegister.add(i);
        System.out.println("\nInteger register contents:");
        for(Integer number : integerRegister)
            System.out.println("- " + number);
    }
}
