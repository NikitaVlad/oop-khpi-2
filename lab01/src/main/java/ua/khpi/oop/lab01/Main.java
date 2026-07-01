package ua.khpi.oop.lab01;

public class Main {
    public static void main (String[] args){
        Client client = new Client("1241", "David Jonse");
        PassengerCar pcar = new PassengerCar("A-321", "type 1", 300, true, 4);
        Truck truck = new Truck("C-2245", "type 2", 250, true, 2500);
        Car pcar2 = new Car("A-321", "type 1", 300);

        System.out.println("Cars before: " + client.getCars());
        System.out.println("Available before: " + pcar.isFree());
        System.out.println("Assigning car...");
        pcar.assignCar(client);
        System.out.println("Available after:  " + pcar.isFree());
        System.out.println("Cars after: " + client.getCars());
        System.out.println("Assigning the same car...");
        pcar.assignCar(client);
        System.out.println("Cars after: " + client.getCars() + "\n");

        System.out.println("toString():");
        System.out.println(client);
        System.out.println(pcar);
        System.out.println(truck + "\n");

        System.out.println("equals(obj) and hashCode():");
        System.out.println("equals: " + pcar.equals(pcar2));
        System.out.println("hashCode #1: " + pcar.hashCode());
        System.out.println("hashCode #2: " + pcar2.hashCode());
    }
}
