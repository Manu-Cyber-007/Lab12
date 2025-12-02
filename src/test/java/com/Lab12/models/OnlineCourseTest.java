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
    void testShowInformationFormat() {
        OnlineCourse oc = new OnlineCourse("Java", 10, "YouTube");
        
        String info = oc.showInformationString();

        assertTrue(
            info.contains("Java") &&
            info.contains("10") &&
            info.contains("YouTube")
       );
    }
}