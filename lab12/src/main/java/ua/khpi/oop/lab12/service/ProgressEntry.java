package ua.khpi.oop.lab12.service;

import ua.khpi.oop.lab12.model.Workout;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class ProgressEntry {
    private List<Workout> workouts;
    private final LocalDate date;

    public ProgressEntry(List<Workout> workouts, LocalDate date){
        this.workouts = workouts;
        this.date = date;
    }

    public List<Workout> getAllWorkouts() {
        return Collections.unmodifiableList(workouts);
    }

    public int totalDuration(){
        return workouts.stream()
                .mapToInt(Workout::getDuration)
                .sum();
    }

    public List<Workout> getWorkoutsByType(String type) {
        return workouts.stream()
                .filter(workout -> workout.getType().equals(type))
                .toList();
    }

    public List<Workout> getWorkoutsSortByDuration() {
        return workouts.stream()
                .sorted(Comparator.comparingInt(Workout::getDuration))
                .collect(Collectors.toList());
    }

    public Map<String, List<Workout>> getWorkoutsGroupedByType(){
        return workouts.stream()
                .collect(Collectors
                        .groupingBy(Workout::getType));
    }

    public Optional<Workout> getLongestWorkout(){
        return workouts.stream()
                .max(Comparator
                        .comparingInt(Workout::getDuration));
    }

    public void completeWorkout(Workout target){
        Optional<Workout> wo = workouts.stream()
                .filter(workout ->
                        workout.getName().equals(target.getName()))
                .findFirst();
        Workout targeted = wo.get();
        targeted.complete();
    }

    public double progress(){
        return (double)
                (workouts.stream()
                        .filter(Workout::isCompleted)
                        .mapToInt(Workout::getDuration)
                        .sum())
                /
                ( workouts.stream()
                        .mapToInt(Workout::getDuration)
                        .sum());
    }

    public List<String> workoutsInfo(){
        return workouts.stream()
                .map(workout -> String.format("%s: workouts %d/%d, exercises %d/%d, completed %s/%s",
                        date,
                        workouts.stream()
                                .filter(Workout::isCompleted)
                                .count(),
                        workouts.stream()
                                .count(),
                        workouts.stream()
                                .filter(Workout::isCompleted)
                                .mapToLong(Workout::getExercisesCount)
                                .sum(),
                        workouts.stream()
                                .mapToLong(Workout::getExercisesCount)
                                .sum(),
                        this.durationToString(
                                workouts.stream()
                                        .filter(Workout::isCompleted)
                                        .mapToInt(Workout::getDuration)
                                        .sum()),
                        this.durationToString(
                                workouts.stream()
                                        .mapToInt(Workout::getDuration)
                                        .sum())))
                .toList();
    }

    public String durationToString(int duration){
        if(duration==0) throw new IllegalArgumentException("Duration cant be zero");
        int hours = duration / 3600;
        int minutes = duration % 3600 / 60;
        int seconds = duration % 60;
        if(hours!=0) return String.format("%d:%02d:%02d", hours, minutes, seconds);
        if(minutes!=0) return String.format("%d:%02d", minutes, seconds);
        return Integer.toString(seconds);
    }
}
