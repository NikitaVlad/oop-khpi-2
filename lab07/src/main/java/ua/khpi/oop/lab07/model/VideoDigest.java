package ua.khpi.oop.lab07.model;

import ua.khpi.oop.lab07.contract.Shareable;

public class VideoDigest implements Shareable {
    private final String videoName;
    private int shares;

    public VideoDigest(String videoName) {
        this.videoName = videoName;
    }

    @Override
    public String share(String platform) {
        shares++;
        return "Video \"" + videoName + "\" shared to " + platform;
    }

    public int getShares(){ return shares; }
}
