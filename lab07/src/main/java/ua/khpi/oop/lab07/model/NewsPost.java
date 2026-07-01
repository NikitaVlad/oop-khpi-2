package ua.khpi.oop.lab07.model;

import ua.khpi.oop.lab07.contract.*;

public class NewsPost implements Publishable, Shareable {
    private final String title;
    private final String platform;
    private boolean published;

    public NewsPost(String title, String platform) {
        this.title = title;
        this.platform = platform;
    }

    @Override
    public String publish() {
        published = true;
        return "Post \"" + title + "\" is now on " + platform;
    }

    @Override
    public String share(String platform) {
        if(published) return "Post \"" + title + "\" shared to " + platform;
        else return null;
    }
}
