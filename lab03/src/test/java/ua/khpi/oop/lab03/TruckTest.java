package ua.khpi.oop.lab03;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TruckTest {
    Truck truck;

    @BeforeEach
    void setUp(){
        truck = new Truck("1", "model", 250, true, 2500);
    }

    @Test
    void capacityTest(){
        assertThrows(IllegalArgumentException.class, () -> {
            new Truck("1", "model", 250, true, 0);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Truck("1", "model", 250, true, -10);
        });
    }

    @Test
    void methodTest(){
        assertEquals(2500, truck.getCargoCapacity());
        truck.assignCar();
        assertFalse(truck.isFree());
    }
}
