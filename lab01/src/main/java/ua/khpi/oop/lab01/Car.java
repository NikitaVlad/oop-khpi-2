package ua.khpi.oop.lab01;
import java.util.Objects;

public class Car {
    private final String id;
    private final String model;
    private final double cost;
    private boolean available;
    public Car(String id, String model, double cost, boolean available){
        this.id = id;
        this.model = model;
        this.cost = cost;
        this.available = available;
    }

    public Car(String id, String model, double cost){
        this.id = id;
        this.model = model;
        this.cost = cost;
        this.available = true;
    }

    public void returnBack(Client client) {
        available = true;
        client.removeCar();
    }

    public void assignCar(Client client) {
        if(!available && client.getCars()<10) return;
        available = false;
        client.addCar();
    }
    public boolean isFree() { return available; }
    public double costPerDay() { return cost; }

    @Override
    public String toString(){
        return "Car{" +
               "id=" + id +
               ", model=" + model +
               ", cost=" + cost +
               ", available=" + available +
               '}';
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (!(obj instanceof Car other)) return false;
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}
