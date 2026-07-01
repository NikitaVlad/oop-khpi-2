package ua.khpi.oop.lab12.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import ua.khpi.oop.lab12.model.*;

import java.time.LocalDate;
import java.util.*;

public class ProgressEntryTest {
    ProgressEntry progressEntry;
    Workout workoutOne;
    Workout workoutTwo;
    Workout workoutThree;
    Workout workoutFour;

    @BeforeEach
    void setUp(){
        Exercise exerciseOne = new Exercise("Exercise 1", 300);
        Exercise exerciseTwo = new Exercise("Exercise 2", 600);
        Exercise exerciseThree = new Exercise("Exercise 3", 900);
        Exercise exerciseFour = new Exercise("Exercise 4", 1200);
        Exercise exerciseFive = new Exercise("Exercise 5", 1500);
        workoutOne = new Workout("Training One", "All", Arrays.asList(
                exerciseOne, exerciseThree
        ));
        workoutTwo = new Workout("Training Two", "Legs", Arrays.asList(
                exerciseTwo, exerciseThree, exerciseFive
        ));
        workoutThree = new Workout("Training Three", "Arms", Arrays.asList(
                exerciseOne, exerciseTwo, exerciseThree, exerciseFour
        ));
        workoutFour = new Workout("Training Four", "All", Arrays.asList(
                exerciseOne, exerciseTwo, exerciseThree, exerciseFour, exerciseFive
        ));
        progressEntry = new ProgressEntry(Arrays.asList(
                workoutOne, workoutTwo, workoutThree, workoutFour
        ), LocalDate.of(2026, 6, 26));
    }

    @Test
    void getAllWorkoutsTest(){
        List<Workout> allWorkouts = progressEntry.getAllWorkouts();
        assertEquals(workoutOne, allWorkouts.get(0));
        assertEquals(workoutTwo, allWorkouts.get(1));
        assertEquals(workoutThree, allWorkouts.get(2));
        assertEquals(workoutFour, allWorkouts.get(3));
    }

    @Test
    void totalDurationTest(){
        assertEquals(11700, progressEntry.totalDuration());
    }

    @Test
    void getWorkoutsByTypeTest(){
        List<Workout> allWorkouts = progressEntry.getWorkoutsByType("All");
        assertEquals(workoutOne, allWorkouts.get(0));
        assertEquals(workoutFour, allWorkouts.get(1));
        assertEquals(workoutTwo, progressEntry.getWorkoutsByType("Legs").get(0));
        assertEquals(workoutThree, progressEntry.getWorkoutsByType("Arms").get(0));
    }

    @Test
    void getWorkoutsSortByDuration(){
        assertEquals(progressEntry.getAllWorkouts(), progressEntry.getWorkoutsSortByDuration());
    }

    @Test
    void getExercisesGroupedByTypeTest(){
        Map<String, List<Workout>> expected = new HashMap<>();
        expected.put("All", Arrays.asList(workoutOne, workoutFour));
        expected.put("Legs", Arrays.asList(workoutTwo));
        expected.put("Arms", Arrays.asList(workoutThree));
        assertEquals(expected, progressEntry.getWorkoutsGroupedByType());
    }

    @Test
    void getLongestWorkoutTest(){
        assertEquals(Optional.of(workoutFour), progressEntry.getLongestWorkout());
    }

    @Test
    void completeWorkoutTest(){
        assertFalse(progressEntry.getAllWorkouts().get(2).isCompleted());
        progressEntry.completeWorkout(workoutThree);
        assertTrue(progressEntry.getAllWorkouts().get(2).isCompleted());
    }

    @Test
    void progressTest(){
        progressEntry.completeWorkout(workoutOne);
        progressEntry.completeWorkout(workoutTwo);
        double a=progressEntry.progress(), e = 0.35897, d = 0.0001;
        assertTrue(e-d <= a && a <= e+d);
    }

    @Test
    void workoutsInfoTest(){
        progressEntry.completeWorkout(workoutOne);
        progressEntry.completeWorkout(workoutTwo);
        assertEquals("2026-06-26: workouts 2/4, exercises 5/14, completed 1:10:00/3:15:00", progressEntry.workoutsInfo().get(0));
    }
}