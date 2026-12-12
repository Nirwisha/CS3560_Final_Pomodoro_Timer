package com.example.pomodoro.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class SessionFactoryTest {
    @Test
    public void testCreateFocusSession() {
        SessionStrategy session = SessionFactory.createSession("focus");

        String expectedType = "FocusSession";
        String actualType = session.getClass().getSimpleName();

        assertEquals(expectedType, actualType);
    }

    @Test
    public void testCreateShortBreakSession() {
        SessionStrategy session = SessionFactory.createSession("short break");

        String expectedType = "ShortBreakSession";
        String actualType = session.getClass().getSimpleName();

        assertEquals(expectedType, actualType);
    }

    @Test
    public void testCreateLongBreakSession() {
        SessionStrategy session = SessionFactory.createSession("long break");

        String expectedType = "LongBreakSession";
        String actualType = session.getClass().getSimpleName();

        assertEquals(expectedType, actualType);
    }

    @Test
    public void testCreateSessionWithInvalidType() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> SessionFactory.createSession("invalid"));

        String expectedMessage = "SESSION_NOT_FOUND";
        String actualMessage = exception.getMessage();

        assertEquals(expectedMessage, actualMessage);
    }

    @Test
    public void testCreateSessionWithNullType() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> SessionFactory.createSession(null));

        String expectedMessage = "SESSION_NOT_FOUND";
        String actualMessage = exception.getMessage();

        assertEquals(expectedMessage, actualMessage);
    }
}
