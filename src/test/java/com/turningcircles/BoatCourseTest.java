package com.turningcircles;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class BoatCourseTest {
    private final BoatCourse course = new BoatCourse();

    @Test
    public void followsTurnAcrossZeroThenReleasesHeading() {
        assertEquals(1920, course.heading(1920));
        course.select(2, 1920);
        course.tick(1920);
        assertEquals(256, course.heading(1920));
        course.tick(0);
        course.tick(128);
        assertEquals(256, course.heading(128));
        course.tick(256);
        assertEquals(384, course.heading(384));
    }

    @Test
    public void replacesCommandAndDropsStalledTurn() {
        course.select(4, 0);
        course.tick(128);
        course.select(15, 128);
        course.tick(128);
        assertEquals(1920, course.heading(128));
        course.tick(128);
        assertEquals(128, course.heading(128));
    }

    @Test
    public void resumesStalledTurnWhenBoatStartsTurning() {
        course.select(4, 0);
        course.tick(0);
        course.tick(0);
        course.tick(0);
        assertEquals(0, course.heading(0));
        course.tick(128);
        assertEquals(512, course.heading(128));
        course.tick(256);
        assertEquals(512, course.heading(256));
    }

    @Test
    public void resumesStalledTurnAcrossZero() {
        course.select(1, 1920);
        course.tick(1920);
        course.tick(1920);
        course.tick(0);
        assertEquals(128, course.heading(0));
    }

    @Test
    public void dropsStalledTurnWhenBoatTurnsAway() {
        course.select(4, 0);
        course.tick(0);
        course.tick(0);
        course.tick(1920);
        assertEquals(1920, course.heading(1920));
        course.tick(0);
        assertEquals(0, course.heading(0));
    }

    @Test
    public void ignoresInvalidSectorsAndResetsOnExit() {
        course.select(0, 512);
        course.select(-1, 512);
        course.select(16, 512);
        assertEquals(0, course.heading(512));
        course.clear();
        assertEquals(512, course.heading(512));
    }
}
