package ua.khpi.oop.lab11.model;

public class Patient {
    private final String name;

    public Patient(String name){
        this.name = name;
    }

    public String getName(){ return name; }
    @Override
    public String toString(){
        return "Patient " + name;
    }
}
