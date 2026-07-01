package ua.khpi.oop.lab11.service;

import ua.khpi.oop.lab11.model.Visit;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

public class MedicalRegistry {
    private List<Visit> visitsInOrder;
    private Map<String, Visit> visitsByID;

    public MedicalRegistry(){
        visitsInOrder = new ArrayList<>();
        visitsByID = new HashMap<>();
    }

    public void add(Visit visit){
        if(visitsByID.containsKey(visit.getId()))
            throw new IllegalArgumentException("Duplicate id");
        visitsInOrder.add(visit);
        visitsByID.put(visit.getId(), visit);
    }

    public Visit remove(String id){
        Visit removed = visitsByID.remove(id);
        if(removed!=null) visitsInOrder.remove(removed);
        return removed;
    }

    public List<Visit> getAllVisits(){ return List.copyOf(visitsInOrder); }
    public int size(){ return visitsInOrder.size(); }
    public boolean isEmpty() { return visitsInOrder.isEmpty(); }

    public Visit findFirstByID(String id){
        return visitsByID.get(id);
    }

    public List<Visit> findByDate(LocalDate time){
        List<Visit> allVisits = new ArrayList<>();
        for(Visit visit : visitsInOrder)
            if(visit.getTime().toLocalDate().equals(time))
                allVisits.add(visit);
        return allVisits;
    }

    public List<Visit> findByPatientName(String name){
        List<Visit> allVisits = new ArrayList<>();
        for(Visit visit : visitsInOrder)
            if(visit.getPatient().getName().equals(name))
                allVisits.add(visit);
        return allVisits;
    }
}
