package ua.khpi.oop.lab05.model;

public class TrainingBall extends BallEquipment {
    private final String material;

    public TrainingBall(String inventoryNumber, double diameter, double pressure, String material){
        super(inventoryNumber, diameter, pressure);
        if(material==null || material.isEmpty()) throw new IllegalArgumentException("Material cant be null or empty");
        this.material=material;
    }

    public String getMaterial() { return material; }

    @Override
    public String description(){
        return super.description() + ", material=" + material;
    }
}
