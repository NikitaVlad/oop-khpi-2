package ua.khpi.oop.lab04;

public class PassengerCar extends Car{
    private final int numOfSeats;
    public PassengerCar(String id, String model, double cost, boolean available, int numOfSeats){
        super(id, model, cost, available);
        if(numOfSeats<=0) throw new IllegalArgumentException("numOfSeats cant be negative or zero");
        this.numOfSeats = numOfSeats;
    }

    public int getNumOfSeats(){ return numOfSeats; }
}
