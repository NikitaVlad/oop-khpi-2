package ua.khpi.oop.lab07.contract;

import org.junit.jupiter.api.Test;
import ua.khpi.oop.lab07.model.NewsPost;
import ua.khpi.oop.lab07.model.PodcastRelease;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class PublishableTest {
    @Test
    void differentImplementationsTest(){
        Publishable[] p = {
                new PodcastRelease("Interfaces", LocalDateTime.now().plusDays(3)),
                new NewsPost("Interfaces", "Reddit")
        };

        assertNotSame(p[0].publish(), p[1].publish());
    }


}
