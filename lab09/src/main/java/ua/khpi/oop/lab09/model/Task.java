package ua.khpi.oop.lab09.model;

public class Task {
    private final String description;

    public Task(String description){
        this.description = description;
    }

    public String description(){ return description; }
    @Override
    public String toString(){
        return "Task{" +
                "description=" + description + '}';
    }
}





