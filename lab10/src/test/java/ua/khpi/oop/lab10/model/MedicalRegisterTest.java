package ua.khpi.oop.lab10.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class MedicalRegisterTest {
    MedicalRegister<String> mr;
    @BeforeEach
    void setUp(){
        mr = new MedicalRegister<>();
    }

    @Test
    void shortConstructorTest(){
        assertTrue(mr.isEmpty());
        assertEquals(8, mr.capacity());
        assertEquals(0, mr.size());
    }

    @Test
    void fullConstructorTest(){
        mr = new MedicalRegister<>(16);
        assertTrue(mr.isEmpty());
        assertEquals(16, mr.capacity());
        assertEquals(0, mr.size());
    }

    @Test
    void NegativeScenarios(){
        assertThrows(IllegalArgumentException.class, () ->
                new MedicalRegister<>(-4));
        assertThrows(IndexOutOfBoundsException.class, () ->
                mr.remove(-2));
        assertThrows(IndexOutOfBoundsException.class, () ->
                mr.get(-2));
        assertThrows(NoSuchElementException.class, () ->
                mr.iterator().next());
    }

    @Test
    void MethodsTest(){
        mr = new MedicalRegister<>(1);
        assertEquals(1, mr.capacity());
        assertEquals(0, mr.size());
        assertTrue(mr.isEmpty());
        mr.add("item1");
        assertFalse(mr.isEmpty());
        assertEquals("item1", mr.get(0));
        assertEquals(1, mr.size());
        mr.add("item2");
        assertEquals(2, mr.capacity());
        assertEquals(2, mr.size());
        assertEquals("item2", mr.remove(1));
        assertEquals(1, mr.size());
    }

    @Test
    void IteratorStringTest(){
        mr.add("one");
        mr.add("two");
        mr.add("three");
        String[] expected = {"one", "two", "three"};
        int count = 0;
        for(String item : mr){
            assertEquals(expected[count++], item);
        }
        assertEquals(3, count);
    }

    @Test
    void IteratorVisitTest(){
        MedicalRegister<Visit> mr2 = new MedicalRegister<>();
        for(int i=0;i<5;i++) mr2.add(new Visit(null, null, null));
        int count = 0;
        for(Visit item : mr2) count++;
        assertEquals(5, count);
    }
}
