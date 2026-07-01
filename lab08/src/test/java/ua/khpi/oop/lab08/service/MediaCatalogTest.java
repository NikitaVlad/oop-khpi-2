package ua.khpi.oop.lab08.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import ua.khpi.oop.lab08.model.*;

public class MediaCatalogTest {

    @Test
    void methodsTest(){
        MediaCatalog mediaCatalog = new MediaCatalog();
        assertEquals(0, mediaCatalog.size());
        mediaCatalog.addPublication(new VideoDigest("Week recap", "Twitter", "Somebody", 360));
        assertEquals(1, mediaCatalog.size());
        mediaCatalog.addPublication(new NewsPost("Java 26 released", "Twitter", "Somebody", "official.something"));
        assertEquals(2, mediaCatalog.size());
        assertTrue(mediaCatalog.findByTitle("Java 26 released").isPresent());
    }
}
