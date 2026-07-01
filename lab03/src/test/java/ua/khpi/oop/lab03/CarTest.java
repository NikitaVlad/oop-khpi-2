package ua.khpi.oop.lab03;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CarTest {
    private Car car;

    @BeforeEach
    void setUp(){
        car = new Car("1", "model", 250, true);
    }

    @Test
    void invalidArgumentTest(){
        assertThrows(IllegalArgumentException.class, () -> {
            new Car(null, "model", 250, true);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Car("1", "", 250, true);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Car("1", "model", -500, true);
        });
    }

    @Test
    void ShortConstructorTest(){
        assertEquals(new Car("1", "model", 250), car);
    }

    @Test
    void MethodsTest(){
        assertTrue(car.isFree());
        car.assignCar();
        assertFalse(car.isFree());
        car.returnBack();
        assertTrue(car.isFree());
        assertEquals(250, car.costPerDay());
    }

    @Test
    void toStringTest(){
        assertEquals("Car{id=1, model=model, cost=250.0, available=true}", car.toString());
    }

    @Test
    void equalsTest(){
        assertTrue(car.equals(new Car("1", "model", 250)));
    }

    @Test
    void hashCodeTest(){
        assertEquals(new Car("1", "model", 250).hashCode(), car.hashCode());
    }
}
