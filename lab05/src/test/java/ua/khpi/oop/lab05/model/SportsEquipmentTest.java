package ua.khpi.oop.lab05.model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SportsEquipmentTest {
    @Test
    void methodsTest(){
        SportsEquipment se = new SportsEquipment("A-25");
        assertEquals("A-25", se.getInventoryNumber());
        assertEquals("SportsEquipment: inventoryNumber=A-25", se.description());
    }
}
