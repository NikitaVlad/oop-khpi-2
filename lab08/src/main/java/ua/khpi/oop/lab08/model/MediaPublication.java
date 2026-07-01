package ua.khpi.oop.lab08.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import ua.khpi.oop.lab08.exception.InvalidPublicationDataException;

public abstract class MediaPublication implements Serializable {
    private static final long serialVersionUID = 1L;

    protected final String title;
    protected final String platform;
    protected final String author;

    public MediaPublication(String title, String platform, String author){
        if(title==null || title.isEmpty()) throw new IllegalArgumentException("Title cant be null or empty");
        if(platform==null || platform.isEmpty()) throw new IllegalArgumentException("Platform cant be null or empty");
        if(author==null || author.isEmpty()) throw new IllegalArgumentException("Author cant be null or empty");
        this.title = title;
        this.platform = platform;
        this.author = author;
    }

    public String getTitle(){ return title; }
    public abstract String toTextLine();
    public static MediaPublication fromTextParts(String[] parts) throws InvalidPublicationDataException{
        switch(parts[0]){
            case "NewsPost": return new NewsPost(
                    parts[1], parts[2], parts[3], parts[4]
            );
            case "PodcastRelease": return new PodcastRelease(
                    parts[1], parts[2], parts[3], LocalDateTime.parse(parts[4])
            );
            case "VideoDigest": return new VideoDigest(
                    parts[1], parts[2], parts[3], Integer.parseInt(parts[4])
            );
            default: throw new InvalidPublicationDataException("Invalid media publication type");
        }
    }
}