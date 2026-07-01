package ua.khpi.oop.lab09.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AssignmentTest {
    Developer dev;
    Task task;
    Sprint sprint;

    @BeforeEach
    void setUp(){
        dev = new Developer("A-1", "dev1");
        task = new Task("Fix unexpected exceptions");
        sprint = new Sprint("Issues");
    }

    @Test
    void DeveloperAndTaskTest(){
        Assignment<Developer, Task> assignment = new Assignment<>(dev, task);
        assignment.complete();
        assertEquals(dev, assignment.getWorker());
        assertEquals(task, assignment.getTask());
        assertEquals("Assignment{worker=Developer{id=A-1, name=dev1}" +
                ", task=Task{description=Fix unexpected exceptions}, completed=true}", assignment.toString());
    }

    @Test
    void DeveloperAndTaskSprintTest(){
        Assignment<Developer, Sprint> assignment = new Assignment<>(dev, sprint);
        assertEquals(dev, assignment.getWorker());
        assertEquals(sprint, assignment.getTask());
    }

    @Test
    void StringAndTaskTest(){
        Assignment<String, Task> assignment = new Assignment<>("dev1", task);
        assertEquals("dev1", assignment.getWorker());
        assertEquals(task, assignment.getTask());
    }

    @Test
    void DeveloperAndStringTest(){
        Assignment<Developer, String> assignment = new Assignment<>(dev, "task");
        assertEquals(dev, assignment.getWorker());
        assertEquals("task", assignment.getTask());
    }

    @Test
    void StringAndStringTest(){
        Assignment<String, String> assignment = new Assignment<>("dev", "task");
        assertEquals("dev", assignment.getWorker());
        assertEquals("task", assignment.getTask());
    }
}
