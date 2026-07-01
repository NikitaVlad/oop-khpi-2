package ua.khpi.oop.lab05.model;

public class SmartTrainingBall extends TrainingBall {
    private final double batteryUsage;

    public SmartTrainingBall(String inventoryNumber, double diameter, double pressure, String material, double batteryUsage){
        super(inventoryNumber, diameter, pressure, material);
        if(batteryUsage<=0) throw new IllegalArgumentException("Battery capacity cant be negative or zero");
        else this.batteryUsage=batteryUsage;
    }

    public double getBatteryCapacity() { return batteryUsage; }

    public int hoursActive(double charge) { return (int) (charge/batteryUsage); }

    @Override
    public String description(){
        return super.description() + ", batteryUsage=" + batteryUsage;
    }
}
