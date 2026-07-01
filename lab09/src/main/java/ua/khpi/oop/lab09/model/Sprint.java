package ua.khpi.oop.lab09.model;

import java.util.ArrayList;
import java.util.List;

public class Sprint {
    private final String name;
    private List<Task> tasks;

    public Sprint(String name){
        this.name = name;
        tasks = new ArrayList<>();
    }

    public void addTask(Task task){
        tasks.add(task);
    }

    @Override
    public String toString(){
        return "Sprint{name=" + name + ", tasks=" +
                tasks.stream().map(Task::toString)
                .reduce((left, right) -> left + ", " + right)
                .orElse("") + '}';
    }
}
