package ua.khpi.oop.lab08.demo;

import java.time.LocalDateTime;
import java.nio.file.Path;
import ua.khpi.oop.lab08.exception.InvalidPublicationDataException;
import ua.khpi.oop.lab08.model.*;
import ua.khpi.oop.lab08.service.MediaCatalog;
import ua.khpi.oop.lab08.io.MediaFileManager;

public class Main {
    public static void main(String[] args){
        MediaCatalog mediaCatalog = new MediaCatalog();
        mediaCatalog.addPublication(new NewsPost("Java 26 released", "Twitter", "Somebody", "official.something"));
        mediaCatalog.addPublication(new PodcastRelease("Input and output files", "YouTube", "Somebody",
                LocalDateTime.of(2026, 6, 26, 12, 0, 0)));
        mediaCatalog.addPublication(new VideoDigest("Week recap", "Twitter", "Somebody", 360));
        MediaFileManager fileManager = new MediaFileManager();
        Path textPath = Path.of("build", "lab08", "publications.txt");
        Path binaryPath = Path.of("build", "lab08", "publications.bin");
        try{
            fileManager.saveAsText(mediaCatalog, textPath);
            MediaCatalog restoredFromText = fileManager.loadFromText(textPath);
            System.out.println("Publications after text restore:");
            restoredFromText.getPublications().forEach(System.out::println);

            fileManager.serialize(restoredFromText, binaryPath);
            MediaCatalog restoredFromBinary = fileManager.deserialize(binaryPath);
            System.out.println("Publications after binary restore:");
            restoredFromBinary.getPublications().forEach(System.out::println);
        } catch(InvalidPublicationDataException exception){
            System.err.println("Domain data error: " + exception.getMessage());
        } catch(Exception exception){
            System.err.println("Unexpected I/O error: " + exception.getMessage());
        }
    }
}