package ua.khpi.oop.lab04;

public class Client {
    private final String id;
    private final String name;
    private int cars;

    public Client(String id, String name) {
        if(id == null || id.isEmpty()) throw new IllegalArgumentException("id must not be null or empty");
        if(name == null || name.isEmpty()) throw new IllegalArgumentException("name must not be null or empty");
        this.id = id;
        this.name = name;
    }

    public int getCars() { return cars; }

    public boolean addCar() {
        if(cars<10){
            cars++;
            return true;
        }
        else return false;
    }

    public boolean removeCar() {
        if(cars>0){
            cars--;
            return true;
        }
        else return false;
    }

    @Override
    public String toString() {
        return "Client{" +
                "id=" + id +
                ", name=" + name +
                ", cars=" + cars +
                '}';
    }
}
