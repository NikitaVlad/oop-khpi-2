package ua.khpi.oop.lab08.service;

import ua.khpi.oop.lab08.model.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MediaCatalog implements Serializable {
    private static final long serialVersionUID = 1L;

    private List<MediaPublication> publications = new ArrayList<>();

    public void addPublication(MediaPublication publication) {
        publications.add(publication);
    }

    public List<MediaPublication> getPublications() {
        return List.copyOf(publications);
    }

    public Optional<MediaPublication> findByTitle(String title) {
        return publications.stream()
                .filter(publication -> publication.getTitle().equalsIgnoreCase(title))
                .findFirst();
    }

    public int size(){
        return publications.size();
    }
}