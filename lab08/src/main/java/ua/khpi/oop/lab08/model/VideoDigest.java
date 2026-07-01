package ua.khpi.oop.lab08.model;

public class VideoDigest extends MediaPublication{
    int length;

    public VideoDigest(String title, String platform, String author, int length){
        super(title, platform, author);
        if(length<=0) throw new IllegalArgumentException("Length cant be zero or negative");
        this.length = length;
    }

    @Override
    public String toTextLine(){
        return String.join(";", "VideoDigest", title, platform, author, Integer.toString(length));
    }
}
