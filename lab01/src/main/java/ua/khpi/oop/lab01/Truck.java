package ua.khpi.oop.lab01;

public class Truck extends Car{
    private final double cargoCapacity;
    public Truck(String id, String model, double cost, boolean available, double cargoCapacity){
        super(id, model, cost, available);
        this.cargoCapacity = cargoCapacity;
    }
}
