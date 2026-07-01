package ua.khpi.oop.lab09.model;

public class Developer {
    private final String id;
    private final String name;

    public Developer(String id, String name){
        this.id = id;
        this.name = name;
    }

    public String getId(){ return id; }
    public String getName(){ return name; }
    @Override
    public String toString(){
        return "Developer{" +
               "id=" + id +
               ", name=" + name + '}';
    }
}
