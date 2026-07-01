package ua.khpi.oop.lab09.demo;

import ua.khpi.oop.lab09.model.*;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static <T extends Comparable<T>> T findValue(List<T> items, T goal) {
        if(items==null || items.isEmpty() || goal==null) return null;
        for(T item : items) if(item.compareTo(goal)==0) return item;
        return null;
    }

    public static void main(String[] args){
        Developer dev1 = new Developer("A-1", "dev1");
        Developer dev2 = new Developer("B-12", "dev2");
        Developer dev3 = new Developer("C-123", "dev3");

        Task task1 = new Task("Fix unexpected exceptions");
        Task task2 = new Task("Add business logic");
        Task task3 = new Task("Fix connection issues");

        Sprint sprint = new Sprint("Issues");
        sprint.addTask(task1);
        sprint.addTask(task3);

        System.out.println("Assignment of <Developer, Task>");
        Assignment<Developer, Task> assignment1 = new Assignment<>(dev1, task2);
        System.out.println(assignment1);

        System.out.println("\nAssignment of <Developer, String>");
        Assignment<Developer, String> assignment2 = new Assignment<>(dev2, "Add generic method");
        assignment2.complete();
        System.out.println(assignment2);

        System.out.println("\nAssignment of <Developer, Sprint>");
        Assignment<Developer, Sprint> assignment3 = new Assignment<>(dev3, sprint);
        System.out.println(assignment3);

        System.out.println("\nGeneric method test");
        System.out.println("for String");
        List<String> line = Arrays.asList("one", "two", "three", "four", "five");
        System.out.println(findValue(line, "three"));
        System.out.println(findValue(line, "six"));

        System.out.println("\nfor Integer");
        List<Integer> intLine = Arrays.asList(1, 7, 15, 62, 137);
        System.out.println(findValue(intLine, 7));
        System.out.println(findValue(intLine, 16));
    }
}
