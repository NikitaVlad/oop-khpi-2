package ua.khpi.oop.lab03;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PassengerCarTest {
    PassengerCar car;

    @BeforeEach
    void setUp(){
        car = new PassengerCar("1", "model", 250, true, 4);
    }

    @Test
    void numOfSeatsTest(){
        assertThrows(IllegalArgumentException.class, () -> {
            new PassengerCar("1", "model", 250, true, 0);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new PassengerCar("1", "model", 250, true, -4);
        });
    }

    @Test
    void methodTest(){
        assertEquals(4, car.getNumOfSeats());
        car.assignCar();
        assertFalse(car.isFree());
    }
}
