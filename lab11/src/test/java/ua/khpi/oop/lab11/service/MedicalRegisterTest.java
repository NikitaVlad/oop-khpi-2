package ua.khpi.oop.lab11.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import ua.khpi.oop.lab11.model.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class MedicalRegisterTest {
    MedicalRegistry mr;
    Visit one;
    Visit two;
    Visit three;

    @BeforeEach
    void setUp(){
        mr = new MedicalRegistry();
        one = new Visit("A1", new Patient("Somebody"),
                LocalDateTime.of(2026, 6, 25, 12, 0), null);
        two = new Visit("A2", new Patient("Someone"),
                LocalDateTime.of(2026, 6, 25, 15, 0), null);
        three = new Visit("A3", new Patient("Name"),
                LocalDateTime.of(2026, 6, 26, 12, 0), null);
    }

    @Test
    void InitialStateTest(){
        assertTrue(mr.isEmpty());
        assertEquals(0, mr.size());
    }

    @Test
    void AddAndDeleteTest(){
        assertTrue(mr.isEmpty());
        mr.add(one);
        assertEquals(1, mr.size());
        mr.add(two);
        assertEquals(2, mr.size());
        mr.add(three);
        assertEquals(3, mr.size());
        mr.remove("A2");
        assertEquals(2, mr.size());
        assertNull(mr.remove("A2"));
        assertThrows(IllegalArgumentException.class, () -> mr.add(one));
    }

    @Test
    void FindByTest(){
        mr.add(one);
        mr.add(two);
        mr.add(three);
        assertEquals(three, mr.findFirstByID("A3"));
        List<Visit> expected = new ArrayList<>();
        expected.add(one);
        expected.add(two);
        assertEquals(expected, mr.findByDate(
                LocalDate.of(2026, 6, 25)));
        expected.remove(two);
        assertEquals(expected, mr.findByPatientName("Somebody"));
    }

    @Test
    void getAllVisitsTest(){
        Visit[] visits = {one, two, three};
        for(int i=0;i<visits.length;i++) mr.add(visits[i]);
        List<Visit> allVisits = mr.getAllVisits();
        for(int i=0;i<visits.length;i++) assertEquals(visits[i], allVisits.get(i));
    }
}