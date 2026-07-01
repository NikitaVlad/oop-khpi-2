package ua.khpi.oop.lab07.demo;
import ua.khpi.oop.lab07.contract.*;
import ua.khpi.oop.lab07.model.*;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args){
        Publishable[] publishables = {
                new PodcastRelease("Interfaces", LocalDateTime.now().plusDays(3)),
                new NewsPost("Java 26 released", "Reddit")
        };

        Shareable[] shareables = {
                new VideoDigest("Weekly Recap"),
                new NewsPost("Java 26 released", "Reddit")
        };

        for(Publishable item : publishables)
            System.out.println(item.publish());

        System.out.println();

        for(Shareable item : shareables)
            System.out.println(item.share("Twitter"));
    }
}
