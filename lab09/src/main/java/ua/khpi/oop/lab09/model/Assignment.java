package ua.khpi.oop.lab09.model;

public class Assignment<TWorker, TTask> {
    private final TWorker worker;
    private final TTask task;
    private boolean isCompleted;

    public Assignment(TWorker worker, TTask task){
        this.worker = worker;
        this.task = task;
    }

    public void complete(){ isCompleted = true; }
    public TWorker getWorker(){ return worker; }
    public TTask getTask(){ return task; }
    @Override
    public String toString(){
        return "Assignment{" +
               "worker=" + worker +
               ", task=" + task +
               ", completed=" + isCompleted + '}';
    }
}
