package ua.khpi.oop.lab04;
import java.util.Objects;

public class Car {
    private final String id;
    private final String model;
    private final double cost;
    private boolean available;

    public Car(String id, String model, double cost, boolean available) {
        if(id == null || id.isEmpty()) throw new IllegalArgumentException("id must not be null or empty");
        if(model == null || model.isEmpty()) throw new IllegalArgumentException("model must not be null or empty");
        if(cost <= 0) throw new IllegalArgumentException("cost cant be negative or zero");
        this.id = id;
        this.model = model;
        this.cost = cost;
        this.available = available;
    }

    public Car(String id, String model, double cost) {
        if(id == null || id.isEmpty()) throw new IllegalArgumentException("id must not be null or empty");
        if(model == null || model.isEmpty()) throw new IllegalArgumentException("model must not be null or empty");
        if(cost <= 0) throw new IllegalArgumentException("cost cant be negative or zero");
        this.id = id;
        this.model = model;
        this.cost = cost;
        this.available = true;
    }

    public boolean returnBack() {
        if(available) return false;
        available = true;
        return true;
    }

    public boolean assignCar() {
        if(!available) return false;
        available = false;
        return true;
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
