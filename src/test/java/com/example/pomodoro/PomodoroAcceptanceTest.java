package com.example.pomodoro;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.pomodoro.application.PomodoroFacade;
import com.example.pomodoro.domain.FocusSession;
import com.example.pomodoro.domain.SessionStrategy;
import com.example.pomodoro.domain.TimerManager;
import com.example.pomodoro.domain.TimerObserver;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PomodoroAcceptanceTest {
    private PomodoroFacade facade;
    private TimerManager timer;
    private TimerObserver observer;
    private List<String> messages;

    @BeforeEach
    public void setUp() {
        facade = new PomodoroFacade();
        timer = TimerManager.getInstance();
        timer.reset();
        facade.selectSession("focus");
        messages = new ArrayList<>();
        observer = messages::add;
        facade.addObserver(observer);
    }

    @AfterEach
    public void tearDown() {
        timer.removeObserver(observer);
        timer.reset();
    }

    @Test
    public void testAC1SelectFocusSetsTimeTo25Minutes() {
        int expectedTime = 25 * 60;
        int actualTime = timer.getRemainingTime();

        assertEquals(expectedTime, actualTime);
    }

    @Test
    public void testAC2InvalidSessionReturnsSessionNotFoundAndLeavesSessionUnchanged() {
        SessionStrategy expectedSession = timer.getSession();
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> facade.selectSession("invalid"));

        String expectedMessage = "SESSION_NOT_FOUND";
        String actualMessage = exception.getMessage();
        SessionStrategy actualSession = timer.getSession();

        assertEquals(expectedMessage, actualMessage);
        assertSame(expectedSession, actualSession);
    }

    @Test
    public void testAC3StartChangesStateToRunningAndBeginsCountdown() {
        facade.start();
        timer.tick();

        String expectedState = "RunningState";
        String actualState = facade.getStateName();
        int expectedTime = 25 * 60 - 1;
        int actualTime = timer.getRemainingTime();

        assertEquals(expectedState, actualState);
        assertEquals(expectedTime, actualTime);
    }

    @Test
    public void testAC4PauseChangesStateAndPreservesRemainingTime() {
        facade.start();
        timer.tick();
        int expectedTime = timer.getRemainingTime();
        facade.pause();
        int actualTime = timer.getRemainingTime();

        String expectedState = "PausedState";
        String actualState = facade.getStateName();

        assertEquals(expectedState, actualState);
        assertEquals(expectedTime, actualTime);
    }

    @Test
    public void testAC5ResumeChangesStateAndContinuesCountdown() {
        facade.start();
        facade.pause();
        int pausedTime = timer.getRemainingTime();
        facade.resume();
        timer.tick();

        String expectedState = "RunningState";
        String actualState = facade.getStateName();
        int expectedTime = pausedTime - 1;
        int actualTime = timer.getRemainingTime();

        assertEquals(expectedState, actualState);
        assertEquals(expectedTime, actualTime);
    }

    @Test
    public void testAC6ResetChangesStateToIdleAndRestoresOriginalDuration() {
        facade.start();
        timer.tick();
        facade.reset();

        String expectedState = "IdleState";
        String actualState = facade.getStateName();
        int expectedTime = 25 * 60;
        int actualTime = timer.getRemainingTime();

        assertEquals(expectedState, actualState);
        assertEquals(expectedTime, actualTime);
    }

    @Test
    public void testAC7CompletionNotifiesObserverAndReturnsToIdle() {
        timer.setRemainingTimeForTesting(1);
        facade.start();
        timer.tick();

        boolean expectedNotification = true;
        boolean actualNotification = messages.contains("Focus session complete!");
        String expectedState = "IdleState";
        String actualState = facade.getStateName();

        assertTrue(actualNotification == expectedNotification);
        assertEquals(expectedState, actualState);
    }

    @Test
    public void testAC8InvalidActionReturnsInvalidActionAndLeavesTimerUnchanged() {
        facade.start();
        int expectedTime = timer.getRemainingTime();
        IllegalStateException exception = assertThrows(IllegalStateException.class, facade::start);

        String expectedMessage = "INVALID_ACTION";
        String actualMessage = exception.getMessage();
        int actualTime = timer.getRemainingTime();
        String expectedState = "RunningState";
        String actualState = facade.getStateName();

        assertEquals(expectedMessage, actualMessage);
        assertEquals(expectedTime, actualTime);
        assertEquals(expectedState, actualState);
    }
}
