package ua.khpi.oop.lab12.model;

import java.util.List;

public class Workout {
    private final String name;
    private final String type;
    private List<Exercise> exercises;
    private boolean isCompleted;

    public Workout(String name, String type, List<Exercise> exercises){
        this.name = name;
        this.type = type;
        this.exercises = exercises;
    }

    public String getName(){ return name; }
    public String getType(){ return type; }
    public List<Exercise> getExercises(){ return List.copyOf(exercises); }
    public boolean isCompleted(){ return isCompleted; }
    public long getExercisesCount(){
        return exercises.stream().count();
    }
    public void complete(){ isCompleted = true; }

    public int getDuration(){
        return exercises.stream()
                .mapToInt(Exercise::getDuration)
                .sum();
    }
}