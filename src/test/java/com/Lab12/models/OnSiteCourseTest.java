package com.Lab12.models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OnSiteCourseTest {

    @Test
    void testRoomAndQuotaAssigned() {
        OnSiteCourse oc = new OnSiteCourse("Redes", 25, "B12", 30);
        assertEquals("B12", oc.getRoom());
        assertEquals(30, oc.getQuota());
    }

    @Test
    void testShowInformationPrintsCorrectFields() {
        OnSiteCourse oc = new OnSiteCourse("Testing", 50, "Franco", "Aula 5", 40);

        // Captura de salida
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(out));

        oc.showInformation();
        String output = out.toString();

        assertTrue(output.contains("[On Site]"));
        assertTrue(output.contains("Testing"));
        assertTrue(output.contains("50 hs"));
        assertTrue(output.contains("Franco"));
        assertTrue(output.contains("Aula 5"));
        assertTrue(output.contains("40"));
    }
}