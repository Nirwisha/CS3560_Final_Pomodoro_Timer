package com.example.pomodoro.application;

import com.example.pomodoro.domain.SessionFactory;
import com.example.pomodoro.domain.TimerManager;
import com.example.pomodoro.domain.TimerObserver;

public class PomodoroFacade {
    private final TimerManager timer = TimerManager.getInstance();

    public void selectSession(String type) {
        timer.setSession(SessionFactory.createSession(type));
    }

    public void start() {
        new StartCommand(timer).execute();
    }
    public void pause() {
        new PauseCommand(timer).execute();
    }
    public void resume() {
        new ResumeCommand(timer).execute();
    }
    public void reset() {
        new ResetCommand(timer).execute();
    }

    public void addObserver(TimerObserver observer) {
        timer.addObserver(observer);
    }

    public String getFormattedRemainingTime() {
        return TimerManager.formatTime(timer.getRemainingTime());
    }

    public String getFormattedOriginalDuration() {
        return timer.getFormattedOriginalDuration();
    }

    public String getStateName() {
        return timer.getState().getClass().getSimpleName();
    }
}
