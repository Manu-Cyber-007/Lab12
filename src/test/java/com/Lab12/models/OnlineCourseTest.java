package com.Lab12.models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OnlineCourseTest {

    @Test
    void testPlatformAssignedCorrectly() {
        OnlineCourse oc = new OnlineCourse("SQL", 20, "Zoom");
        assertEquals("Zoom", oc.getPlatform());
    }

    @Test
    void testShowInformationPrintsCorrectFields() {
        OnlineCourse oc = new OnlineCourse("Java", 40, "Ana", "Moodle");

        // Capturar salida por consola
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(out));

        oc.showInformation();
        String output = out.toString();

        assertTrue(output.contains("[Online]"));
        assertTrue(output.contains("Java"));
        assertTrue(output.contains("40 hs"));
        assertTrue(output.contains("Ana"));
        assertTrue(output.contains("Moodle"));
    }
}