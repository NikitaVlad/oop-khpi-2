package ua.khpi.oop.lab01;

public class Client {
    private final String id;
    private final String name;
    private int cars;

    public Client(String id, String name){
        this.id = id;
        this.name = name;
    }

    public int getCars() { return cars; }
    public void addCar() { cars++; }
    public void removeCar() { cars--; }

    @Override
    public String toString(){
        return "Client{" +
                "id=" + id +
                ", name=" + name +
                ", cars=" + cars +
                '}';
    }
}
