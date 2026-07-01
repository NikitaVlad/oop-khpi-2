package ua.khpi.oop.lab04;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import static org.testng.Assert.*;
import org.testng.annotations.Test;
import java.time.LocalDate;

public class RentalTestNG {
    Car car;
    Client client;
    LocalDate date;

    @DataProvider(name = "illegalArgumentsRental")
    public Object[][] illegalArgumentsRental() {
        return new Object[][]{
                {null, client, date},
                {car, null, date},
                {car, client, null}
        };
    }

    @BeforeMethod
    void setUp() {
        car = new Car("1", "model", 250);
        client = new Client("1", "name");
        date = LocalDate.of(2026, 6, 5);
    }

    @Test(dataProvider = "illegalArgumentsRental")
    void constructorFirstTest(Car car, Client client, LocalDate date) {
        assertThrows(IllegalArgumentException.class, () -> {
            new Rental(car, client, date);
        });
    }

    @Test
    void constructorSecondTest() {
        while(client.addCar());
        assertThrows(IllegalArgumentException.class, () -> {
            new Rental(car, client, date);
        });
    }

    @Test
    void constructorThirdTest() {
        car.assignCar();
        assertThrows(IllegalArgumentException.class, () -> {
            new Rental(car, client, date);
        });
    }

    @Test
    void rentalFirstTest() {
        Rental rental = new Rental(car, client, date);
        assertEquals(rental.totalCost(), 0);
        rental.finish(LocalDate.of(2026, 6, 1));
        assertFalse(rental.finished());
        rental.finish(LocalDate.of(2026, 6, 25));
        assertTrue(rental.finished());
        assertEquals(rental.totalCost(), 5000.0);
    }

    @Test
    void rentalSecondTest() {
        Rental rental = new Rental(car, client, date);
        rental.finish(LocalDate.of(2026, 11, 12));
        assertEquals(rental.totalCost(), 40000.0);
    }

    @Test
    void rentalThirdTest() {
        Rental rental = new Rental(car, client, date);
        rental.finish();
        assertTrue(rental.finished());
    }
}