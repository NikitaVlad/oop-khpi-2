package ua.khpi.oop.lab05.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SmartTrainingBallTest {
    SmartTrainingBall stb;

    @BeforeEach
    void setUp(){
        stb = new SmartTrainingBall("E-23", 25, 1, "rubber", 12.5);
    }

    @Test
    void methodsTest(){
        assertEquals("E-23", stb.getInventoryNumber());
        assertEquals(25.0, stb.getDiameter());
        double l = stb.getDiameter()*3.1415, d = 0.1;
        assertTrue((l+d)>stb.getLength() || stb.getLength()<(l-d));
        assertEquals(1.0, stb.getPressure());
        stb.setPressure(1.2);
        assertEquals(1.2, stb.getPressure());
        assertEquals("rubber", stb.getMaterial());
        assertEquals(12.5, stb.getBatteryCapacity());
        assertEquals(8, stb.hoursActive(100));
        assertEquals("SportsEquipment: inventoryNumber=E-23, diameter=25.0" +
                ", pressure=1.2, material=rubber, batteryUsage=12.5", stb.description());
    }

    @Test
    void inherenceTest(){
        assertTrue(stb instanceof SportsEquipment);
    }
}
