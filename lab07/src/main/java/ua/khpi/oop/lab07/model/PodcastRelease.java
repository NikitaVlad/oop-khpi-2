package ua.khpi.oop.lab07.model;

import ua.khpi.oop.lab07.contract.Publishable;
import java.time.LocalDateTime;

public class PodcastRelease implements Publishable {
    private final String title;
    private final LocalDateTime date;

    public PodcastRelease(String title, LocalDateTime date) {
        this.title = title;
        this.date = date;
    }

    @Override
    public String publish() {
        return "Podcast \"" + title + "\" will be uploaded in " + date;
    }
}
