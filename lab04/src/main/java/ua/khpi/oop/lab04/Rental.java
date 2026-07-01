package ua.khpi.oop.lab04;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Rental {
    private final Car car;
    private final Client client;
    private final LocalDate start;
    private LocalDate end;
    private boolean isDone;

    public Rental(Car car, Client client, LocalDate start) {
        if(car == null) throw new IllegalArgumentException("car must not be null");
        if(client == null) throw new IllegalArgumentException("client must not be null");
        if(start == null) throw new IllegalArgumentException("date must not be null");
        if(!(car.assignCar())) throw new IllegalArgumentException("Car is not available.");
        if(!(client.addCar())) throw new IllegalArgumentException("Max amount of cars for client reached.");
        this.car = car;
        this.client = client;
        this.start = start;
    }

    public boolean finish(LocalDate end) {
        if(car.isFree() || !start.isBefore(end)) return false;
        this.end = end;
        car.returnBack();
        client.removeCar();
        isDone = true;
        return true;
    }

    public boolean finish() {
        if(car.isFree()) return false;
        end = LocalDate.now();
        car.returnBack();
        client.removeCar();
        isDone = true;
        return true;
    }

    public boolean finished(){ return isDone; }

    public double totalCost() {
        if(isDone) return ChronoUnit.DAYS.between(start, end)*car.costPerDay();
        else return 0;
    }

    @Override
    public String toString(){
        return "Assignment{" +
                "car=" + car +
                ", client=" + client +
                ", start=" + start +
                ", end=" + end +
                ", isDone=" + isDone +
                '}';
    }
}
