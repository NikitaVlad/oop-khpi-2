package ua.khpi.oop.lab05.model;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class CompetitionBallTest {
    CompetitionBall cb;

    @BeforeEach
    void setUp(){
        cb = new CompetitionBall("C-124", 25, 1, 500);
    }

    @Test
    void methodsTest(){
        assertEquals(500.0, cb.getWeight());
        assertEquals("SportsEquipment: inventoryNumber=C-124" +
                ", diameter=25.0, pressure=1.0, weight=500.0", cb.description());
    }

    @Test
    void inherenceTest(){
        assertTrue(cb instanceof BallEquipment);
    }
}
