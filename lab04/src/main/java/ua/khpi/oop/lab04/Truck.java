package ua.khpi.oop.lab04;

public class Truck extends Car{
    private final int cargoCapacity;
    public Truck(String id, String model, double cost, boolean available, int cargoCapacity){
        super(id, model, cost, available);
        if(cargoCapacity<=0) throw new IllegalArgumentException("cargoCapacity cant be negative or zero");
        this.cargoCapacity = cargoCapacity;
    }

    public int getCargoCapacity(){ return cargoCapacity; }
}
