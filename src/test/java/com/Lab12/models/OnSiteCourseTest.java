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
    void testShowInformation() {
        OnlineCourse oc = new OnlineCourse("Java", 15, "YouTube");

        String info = oc.showInformationString();

        assertTrue(
            info.contains("Java") &&
            info.contains("15") &&
            info.contains("YouTube")
            );
    }
}