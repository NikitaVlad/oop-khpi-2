package ua.khpi.oop.lab03;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClientTest {
    Client client;

    @BeforeEach
    void setUp(){
        client = new Client("1", "name");
    }

    @Test
    void invalidArgumentTest(){
        assertThrows(IllegalArgumentException.class, () -> {
            new Client(null, "name");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Client("1", "");
        });
    }

    @Test
    void methodsTest(){
        assertEquals(0, client.getCars());
        client.addCar();
        assertEquals(1, client.getCars());
        client.removeCar();
        assertEquals(0, client.getCars());
        assertEquals("Client{id=1, name=name, cars=0}", client.toString());
    }



}
