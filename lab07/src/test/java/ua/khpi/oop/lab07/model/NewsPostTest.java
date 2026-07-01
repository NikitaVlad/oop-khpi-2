package ua.khpi.oop.lab07.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NewsPostTest {
    @Test
    void methodsTest(){
        NewsPost np = new NewsPost("Java 26 released", "Reddit");
        assertNull(np.share("Twitter"));

        assertEquals("Post \"Java 26 released\" is now on Reddit", np.publish());

        assertEquals("Post \"Java 26 released\" shared to Twitter", np.share("Twitter"));

        assertNotSame(np.publish(), np.share("Twitter"));
    }
}
