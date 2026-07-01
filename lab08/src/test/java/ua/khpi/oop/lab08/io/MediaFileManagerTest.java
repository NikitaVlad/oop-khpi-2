package ua.khpi.oop.lab08.io;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import ua.khpi.oop.lab08.exception.InvalidPublicationDataException;
import ua.khpi.oop.lab08.model.VideoDigest;
import ua.khpi.oop.lab08.service.MediaCatalog;

public class MediaFileManagerTest {
    @TempDir
    Path tempDir;

    Path file;

    @BeforeEach
    void setUp(){
        file = tempDir.resolve("test.txt");
    }

    @Test
    void textFormatTest() throws Exception {
        MediaCatalog mediaCatalog = new MediaCatalog();
        mediaCatalog.addPublication(new VideoDigest("Week recap", "Twitter", "Somebody", 360));
        MediaFileManager fileManager = new MediaFileManager();
        fileManager.saveAsText(mediaCatalog, file);
        MediaCatalog loaded = fileManager.loadFromText(file);
        assertEquals(1, loaded.size());
        assertEquals("Week recap", loaded.getPublications().getFirst().getTitle());
    }

    @Test
    void binaryFormatTest() throws Exception {
        MediaCatalog mediaCatalog = new MediaCatalog();
        mediaCatalog.addPublication(new VideoDigest("Week recap", "Twitter", "Somebody", 360));
        MediaFileManager fileManager = new MediaFileManager();
        fileManager.serialize(mediaCatalog, file);
        MediaCatalog loaded = fileManager.deserialize(file);
        assertEquals(1, loaded.size());
        assertEquals("Week recap", loaded.getPublications().getFirst().getTitle());
    }

    @Test
    void customExceptionTestOne() throws Exception {
        Files.writeString(file, "MediaPublication;title;platform;author;source", StandardCharsets.UTF_8);
        MediaFileManager fileManager = new MediaFileManager();
        InvalidPublicationDataException e = assertThrows(InvalidPublicationDataException.class,
                () -> fileManager.loadFromText(file));
        assertEquals("Invalid media publication type", e.getMessage());
    }

    @Test
    void customExceptionTestTwo() throws Exception {
        Files.writeString(file, "NewsPost;title;platform;author;source;another", StandardCharsets.UTF_8);
        MediaFileManager fileManager = new MediaFileManager();
        InvalidPublicationDataException e = assertThrows(InvalidPublicationDataException.class,
                () -> fileManager.loadFromText(file));
        assertEquals("Invalid field count", e.getMessage());
    }

    @Test
    void customExceptionTestThree() throws Exception {
        Files.writeString(file, "VideoDigest;title;platform;author;360.5", StandardCharsets.UTF_8);
        MediaFileManager fileManager = new MediaFileManager();
        InvalidPublicationDataException e = assertThrows(InvalidPublicationDataException.class,
                () -> fileManager.loadFromText(file));
        assertEquals("Invalid publication data", e.getMessage());
    }
}