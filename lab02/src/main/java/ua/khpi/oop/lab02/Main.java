package ua.khpi.oop.lab02;
import java.time.LocalDate;

public class Main {
    public static void main (String[] args){
        Client client = new Client("1241", "David Jonse");
        PassengerCar pcar = new PassengerCar("A-321", "type 1", 300, true, 4);
        LocalDate date = LocalDate.of(2026, 6, 5);
        Rental rental = new Rental(pcar, client, date);
        rental.finish();

        double cost = rental.totalCost();
        System.out.println("Total cost");
        System.out.println(cost);

        System.out.println("\nRental.toSrting()");
        System.out.println(rental);
    }
}
