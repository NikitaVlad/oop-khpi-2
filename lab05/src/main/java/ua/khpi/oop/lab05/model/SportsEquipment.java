package ua.khpi.oop.lab05.model;

public class SportsEquipment {
    private final String inventoryNumber;

    public SportsEquipment(String inventoryNumber){
        if(inventoryNumber==null || inventoryNumber.isEmpty()) throw new IllegalArgumentException("Inventory number cant be null or empty");
        else this.inventoryNumber = inventoryNumber;
    }

    public String getInventoryNumber() { return inventoryNumber; }

    public String description(){
        return "SportsEquipment: inventoryNumber=" + inventoryNumber;
    }
}
