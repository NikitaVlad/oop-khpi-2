package ua.khpi.oop.lab05.model;

public class CompetitionBall extends BallEquipment {
    private final double weight;

    public CompetitionBall(String inventoryNumber, double diameter, double pressure, double weight){
        super(inventoryNumber, diameter, pressure);
        if(weight<=0) throw new IllegalArgumentException("Weight cant be negative or zero");
        this.weight=weight;
    }

    public double getWeight() { return weight; }

    @Override
    public String description(){
        return super.description() + ", weight=" + weight;
    }
}
