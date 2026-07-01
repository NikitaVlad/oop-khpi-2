package ua.khpi.oop.lab12.demo;

import ua.khpi.oop.lab12.model.*;
import ua.khpi.oop.lab12.service.ProgressEntry;

import java.time.LocalDate;
import java.util.Arrays;

public class Main {
    public static void main(String[] args){
        Exercise running = new Exercise("Running", 600);
        Exercise pushups = new Exercise("Push-up", 300);
        Exercise squats = new Exercise("Squat", 300);
        Exercise burpee = new Exercise("Burpee", 900);
        Exercise lunges = new Exercise("Lunge", 600);
        Exercise pullups = new Exercise("Pull-up", 600);
        Exercise plank = new Exercise("Plank", 180);

        Workout workoutOne = new Workout("Warm-up", "All", Arrays.asList(
                running, pushups, squats
        ));
        Workout workoutTwo = new Workout("Training One", "Legs", Arrays.asList(
                running, squats, burpee, lunges
        ));
        Workout workoutThree = new Workout("Training Two", "Arms", Arrays.asList(
                pushups, burpee, pullups, plank
        ));
        Workout workoutFour = new Workout("End", "All", Arrays.asList(
                running, pushups, pullups
        ));

        ProgressEntry entry = new ProgressEntry(Arrays.asList(
                workoutOne, workoutTwo, workoutThree, workoutFour
        ), LocalDate.of(2026, 6, 25));
        entry.completeWorkout(workoutOne);
        entry.completeWorkout(workoutTwo);

        System.out.println("All workouts");
        entry.getAllWorkouts().forEach(System.out::println);

        System.out.println("\nTotal duration");
        System.out.println(entry.durationToString(entry.totalDuration()));

        System.out.println("\nWorkouts with type \"All\"");
        entry.getWorkoutsByType("All").forEach(workout -> System.out.println(": " + workout.getName()));

        System.out.println("\nWorkouts sorted by duration");
        entry.getWorkoutsSortByDuration().forEach(workout -> System.out.println(": " + workout.getName()));

        System.out.println("\nWorkouts grouped by type");
        entry.getWorkoutsGroupedByType().forEach((type, workouts) -> {
            System.out.print(type + ": ");
            workouts.forEach(workout -> System.out.print(workout.getName()+"; "));
            System.out.print("\n");
        });

        System.out.println("\nLongest workout");
        System.out.println(entry.getLongestWorkout().get().getName());

        System.out.println("\nProgress");
        System.out.printf("%.2f%%\n", entry.progress()*100);

        System.out.println("\nDay info");
        System.out.println(entry.workoutsInfo().get(0));
    }
}
