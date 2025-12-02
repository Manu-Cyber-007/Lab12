package com.Lab12.models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CourseTest {

    @Test
    void testConstructorWithoutProfessor() {
        Course c = new Course("Java", 40);
        assertEquals("Java", c.getTitle());
        assertEquals(40, c.getDuration());
        assertEquals("Unassigned", c.getProfessor());
    }

    @Test
    void testConstructorWithProfessor() {
        Course c = new Course("Python", 30, "Manuela");
        assertEquals("Python", c.getTitle());
        assertEquals(30, c.getDuration());
        assertEquals("Manuela", c.getProfessor());
    }

    @Test
    void testShowInformationString() {
        Course c = new Course("Test", 10);
        String info = c.showInformationString();
        assertEquals("", info, "Course base debe devolver un string vacío.");
    }
}