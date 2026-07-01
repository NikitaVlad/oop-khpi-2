package ua.khpi.oop.lab08.io;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import ua.khpi.oop.lab08.model.*;
import ua.khpi.oop.lab08.service.MediaCatalog;
import ua.khpi.oop.lab08.exception.InvalidPublicationDataException;

public class MediaFileManager {
    public void saveAsText(MediaCatalog mediaCatalog, Path path) throws IOException {
        ensureParentDirectory(path);
        List<String> lines = mediaCatalog.getPublications().stream()
                .map(MediaPublication::toTextLine)
                .toList();
        Files.write(path, lines, StandardCharsets.UTF_8);
    }

    public MediaCatalog loadFromText(Path path) throws IOException, InvalidPublicationDataException {
        MediaCatalog mediaCatalog = new MediaCatalog();
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        for(String line : lines){
            if(line.isBlank()) continue;
            String[] parts = line.split(";");
            if(parts.length != 5)
                throw new InvalidPublicationDataException("Invalid field count");
            try{
                mediaCatalog.addPublication(MediaPublication.fromTextParts(parts));
            } catch (RuntimeException exception){
            throw new InvalidPublicationDataException("Invalid publication data", exception);
            }
        }
        return mediaCatalog;
    }

    public void serialize(MediaCatalog mediaCatalog, Path path) throws IOException {
        ensureParentDirectory(path);
        try(ObjectOutputStream outputStream = new ObjectOutputStream(Files.newOutputStream(path))) {
            outputStream.writeObject(mediaCatalog);
        }
    }

    public MediaCatalog deserialize(Path path) throws IOException, ClassNotFoundException {
        try(ObjectInputStream inputStream = new ObjectInputStream(Files.newInputStream(path))) {
            return (MediaCatalog) inputStream.readObject();
        }
    }

    private void ensureParentDirectory(Path path) throws IOException {
        Path parent = path.getParent();
        if(parent!=null) Files.createDirectories(parent);
    }
}
