package ua.khpi.oop.lab01;

public class PassengerCar extends Car{
    private final int numOfSeats;
    public PassengerCar(String id, String model, double cost, boolean available, int numOfSeats){
        super(id, model, cost, available);
        this.numOfSeats = numOfSeats;
    }
}
