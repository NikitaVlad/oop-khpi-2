package ua.khpi.oop.lab12.model;

public class Exercise {
    private final String description;
    private final int duration;

    public Exercise(String description, int duration) {
        this.description = description;
        this.duration = duration;
    }

    public String getDescription() { return description; }
    public int getDuration() { return duration; }
}
