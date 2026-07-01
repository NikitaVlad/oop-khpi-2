package ua.khpi.oop.lab11.model;

public class Prescription {
    public final String name;
    public final String dose;

    public Prescription(String name, String dose){
        this.name = name;
        this.dose = dose;
    }

    public String getName(){ return name; }
    public String getDose(){ return dose; }
    @Override
    public String toString(){
        return "Prescription " + name + ", dose " + dose;
    }
}