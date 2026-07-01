package ua.khpi.oop.lab08.model;

import java.time.LocalDateTime;

public class PodcastRelease extends MediaPublication{
    LocalDateTime date;

    public PodcastRelease(String title, String platform, String author, LocalDateTime date){
        super(title, platform, author);
        if(date==null) throw new IllegalArgumentException("Date cant be null");
        this.date = date;
    }

    @Override
    public String toTextLine(){
        return String.join(";", "PodcastRelease", title, platform, author, date.toString());
    }
}
