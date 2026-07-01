package ua.khpi.oop.lab09.demo;

import static ua.khpi.oop.lab09.demo.Main.findValue;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class findValueTest {

    @Test
    void negativeScenariosTest(){
        List<String> list = null;
        assertNull(findValue(list, "no"));
        list = new ArrayList<>();
        assertNull(findValue(list, "no"));
        list.add("one");
        assertNull(findValue(list, "no"));
    }

    @Test
    void forIntegerTest(){
        List<Integer> list = Arrays.asList(1, 23, 55, 312, 0);
        assertEquals(1,  findValue(list, 1));
        assertEquals(0,  findValue(list, 0));
    }

    @Test
    void forDoubleTest(){
        List<Double> list = Arrays.asList(1.0, 23.12, 55.3, 312.9, 0.4);
        assertEquals(23.12,  findValue(list, 23.12));
        assertEquals(55.3,  findValue(list, 55.3));
    }
}