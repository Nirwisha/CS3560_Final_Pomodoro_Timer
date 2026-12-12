package com.example.pomodoro.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TimerManagerTest {
    private TimerManager timer;

    @BeforeEach
    public void setUp() {
        timer = TimerManager.getInstance();
        timer.reset();
        timer.setSession(new FocusSession());
    }

    @AfterEach
    public void tearDown() {
        timer.reset();
    }

    @Test
    public void testSingletonReturnsSameInstance() {
        TimerManager expectedInstance = TimerManager.getInstance();
        TimerManager actualInstance = TimerManager.getInstance();

        assertSame(expectedInstance, actualInstance);
    }

    @Test
    public void testStartChangesIdleToRunning() {
        timer.start();

        String expectedState = "RunningState";
        String actualState = timer.getState().getClass().getSimpleName();

        assertEquals(expectedState, actualState);
    }

    @Test
    public void testPauseChangesRunningToPaused() {
        timer.start();
        timer.pause();

        String expectedState = "PausedState";
        String actualState = timer.getState().getClass().getSimpleName();

        assertEquals(expectedState, actualState);
    }

    @Test
    public void testResumeChangesPausedToRunning() {
        timer.start();
        timer.pause();
        timer.resume();

        String expectedState = "RunningState";
        String actualState = timer.getState().getClass().getSimpleName();

        assertEquals(expectedState, actualState);
    }

    @Test
    public void testResetRestoresDurationAndIdleState() {
        timer.start();
        timer.tick();
        timer.reset();

        int expectedRemainingTime = 25 * 60;
        int actualRemainingTime = timer.getRemainingTime();
        String expectedState = "IdleState";
        String actualState = timer.getState().getClass().getSimpleName();

        assertEquals(expectedRemainingTime, actualRemainingTime);
        assertEquals(expectedState, actualState);
    }

    @Test
    public void testResumeWhileIdleIsInvalid() {
        IllegalStateException exception = assertThrows(IllegalStateException.class, timer::resume);

        String expectedMessage = "INVALID_ACTION";
        String actualMessage = exception.getMessage();

        assertEquals(expectedMessage, actualMessage);
    }

    @Test
    public void testPauseWhileIdleIsInvalid() {
        IllegalStateException exception = assertThrows(IllegalStateException.class, timer::pause);

        String expectedMessage = "INVALID_ACTION";
        String actualMessage = exception.getMessage();

        assertEquals(expectedMessage, actualMessage);
    }

    @Test
    public void testCountdownDecreasesByOneSecond() {
        timer.setRemainingTimeForTesting(5);
        timer.start();
        timer.tick();

        int expectedRemainingTime = 4;
        int actualRemainingTime = timer.getRemainingTime();

        assertEquals(expectedRemainingTime, actualRemainingTime);
    }
}
