package ua.khpi.oop.lab03;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;

public class RentalTest {
    Rental rnt;

    @BeforeEach
    void setUp(){
        rnt = new Rental(
            new Car("1", "model", 250, true),
            new Client("1", "name"),
            LocalDate.of(2026, 6, 5)
        );
    }

    @Test
    void methodsTest(){
        assertEquals(0, rnt.totalCost());
        rnt.finish(LocalDate.of(2026, 6, 2));
        assertFalse(rnt.finished());
        rnt.finish(LocalDate.of(2026, 6, 22));
        assertTrue(rnt.finished());
        assertEquals(4250.0, rnt.totalCost());
        assertEquals("Assignment{" +
                "car=Car{id=1, model=model, cost=250.0, available=true}" +
                ", client=Client{id=1, name=name, cars=0}" +
                ", start=2026-06-05, end=2026-06-22, isDone=true}", rnt.toString());
    }
}
