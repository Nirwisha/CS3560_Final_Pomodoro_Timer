package com.example.pomodoro.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class SessionStrategyTest {
    @Test
    public void testFocusSessionDurationAndMessage() {
        SessionStrategy session = new FocusSession();

        int expectedDuration = 25;
        int actualDuration = session.getDurationMinutes();
        String expectedMessage = "Focus session complete!";
        String actualMessage = session.getCompletionMessage();

        assertEquals(expectedDuration, actualDuration);
        assertEquals(expectedMessage, actualMessage);
    }

    @Test
    public void testShortBreakSessionDurationAndMessage() {
        SessionStrategy session = new ShortBreakSession();

        int expectedDuration = 5;
        int actualDuration = session.getDurationMinutes();
        String expectedMessage = "Short break complete!";
        String actualMessage = session.getCompletionMessage();

        assertEquals(expectedDuration, actualDuration);
        assertEquals(expectedMessage, actualMessage);
    }

    @Test
    public void testLongBreakSessionDurationAndMessage() {
        SessionStrategy session = new LongBreakSession();

        int expectedDuration = 15;
        int actualDuration = session.getDurationMinutes();
        String expectedMessage = "Long break complete!";
        String actualMessage = session.getCompletionMessage();

        assertEquals(expectedDuration, actualDuration);
        assertEquals(expectedMessage, actualMessage);
    }
}
