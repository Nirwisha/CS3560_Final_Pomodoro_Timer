package com.example.pomodoro.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class TimeFormattingTest {
    @Test
    public void testFormatZeroSeconds() {
        String expectedTime = "00:00";
        String actualTime = TimerManager.formatTime(0);

        assertEquals(expectedTime, actualTime);
    }

    @Test
    public void testFormatMinutesAndSeconds() {
        String expectedTime = "25:07";
        String actualTime = TimerManager.formatTime(25 * 60 + 7);

        assertEquals(expectedTime, actualTime);
    }

    @Test
    public void testFormatAddsLeadingZeros() {
        String expectedTime = "05:03";
        String actualTime = TimerManager.formatTime(5 * 60 + 3);

        assertEquals(expectedTime, actualTime);
    }
}
