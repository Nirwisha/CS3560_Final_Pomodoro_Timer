package com.example.pomodoro.domain;

public class IdleState implements TimerState {
    public void start(TimerManager timer) {
        timer.requireSession();
        timer.setState(new RunningState());
        timer.startCountdown();
    }

    public void pause(TimerManager timer) { throw invalidAction(); }
    public void resume(TimerManager timer) { throw invalidAction(); }

    public void reset(TimerManager timer) {
        timer.restoreOriginalDuration();
    }

    private IllegalStateException invalidAction() {
        return new IllegalStateException("INVALID_ACTION");
    }
}
