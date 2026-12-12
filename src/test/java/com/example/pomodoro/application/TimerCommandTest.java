package com.example.pomodoro.application;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.pomodoro.domain.FocusSession;
import com.example.pomodoro.domain.TimerManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TimerCommandTest {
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
    public void testStartCommandStartsTimer() {
        TimerCommand command = new StartCommand(timer);
        command.execute();

        String expectedState = "RunningState";
        String actualState = timer.getState().getClass().getSimpleName();

        assertEquals(expectedState, actualState);
    }

    @Test
    public void testPauseCommandPausesTimer() {
        new StartCommand(timer).execute();
        TimerCommand command = new PauseCommand(timer);
        command.execute();

        String expectedState = "PausedState";
        String actualState = timer.getState().getClass().getSimpleName();

        assertEquals(expectedState, actualState);
    }

    @Test
    public void testResumeCommandResumesTimer() {
        new StartCommand(timer).execute();
        new PauseCommand(timer).execute();
        TimerCommand command = new ResumeCommand(timer);
        command.execute();

        String expectedState = "RunningState";
        String actualState = timer.getState().getClass().getSimpleName();

        assertEquals(expectedState, actualState);
    }

    @Test
    public void testResetCommandResetsTimer() {
        new StartCommand(timer).execute();
        timer.tick();
        TimerCommand command = new ResetCommand(timer);
        command.execute();

        String expectedState = "IdleState";
        String actualState = timer.getState().getClass().getSimpleName();
        int expectedRemainingTime = 25 * 60;
        int actualRemainingTime = timer.getRemainingTime();

        assertEquals(expectedState, actualState);
        assertEquals(expectedRemainingTime, actualRemainingTime);
    }
}
