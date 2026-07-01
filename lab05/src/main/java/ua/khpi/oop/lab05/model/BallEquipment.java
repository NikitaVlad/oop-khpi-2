package ua.khpi.oop.lab05.model;

public class BallEquipment extends SportsEquipment {
    final private double diameter;
    private double pressure;

    public BallEquipment(String inventoryNumber, double diameter, double pressure){
        super(inventoryNumber);
        if(diameter<=0) throw new IllegalArgumentException("Diameter cant be negative or zero");
        if(pressure<=0) throw new IllegalArgumentException("Pressure cant be negative or zero");
        this.diameter=diameter;
        this.pressure=pressure;
    }

    public double getDiameter() { return diameter; }
    public double getLength() { return diameter*Math.PI; }
    public double getPressure() { return pressure; }
    public void setPressure(double newpressure) { pressure = newpressure; }

    @Override
    public String description(){
        return super.description() + ", diameter=" + diameter + ", pressure=" + pressure;
    }
}
