package com.example.pomodoro.domain;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ObserverNotificationTest {
    private TimerManager timer;
    private List<String> messages;
    private TimerObserver observer;

    @BeforeEach
    public void setUp() {
        timer = TimerManager.getInstance();
        timer.reset();
        timer.setSession(new FocusSession());
        messages = new ArrayList<>();
        observer = messages::add;
        timer.addObserver(observer);
    }

    @AfterEach
    public void tearDown() {
        timer.removeObserver(observer);
        timer.reset();
    }

    @Test
    public void testStartNotifiesRemainingTime() {
        timer.start();

        boolean expectedNotification = true;
        boolean actualNotification = messages.contains("Remaining time: 25:00");

        assertTrue(actualNotification == expectedNotification);
    }

    @Test
    public void testCompletionNotifiesObserver() {
        timer.setRemainingTimeForTesting(1);
        timer.start();
        timer.tick();

        boolean expectedNotification = true;
        boolean actualNotification = messages.contains("Focus session complete!");

        assertTrue(actualNotification == expectedNotification);
    }
}
