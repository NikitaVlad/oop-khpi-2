package ua.khpi.oop.lab08.model;

public class NewsPost extends MediaPublication{
    String source;

    public NewsPost(String title, String platform, String author, String source){
        super(title, platform, author);
        if(source==null || source.isEmpty()) throw new IllegalArgumentException("Source cant be null or empty");
        this.source = source;
    }

    @Override
    public String toTextLine(){
        return String.join(";", "NewsPost", title, platform, author, source);
    }
}
