package com.example.pomodoro.domain;

public class PausedState implements TimerState {
    public void start(TimerManager timer) { throw invalidAction(); }
    public void pause(TimerManager timer) { throw invalidAction(); }

    public void resume(TimerManager timer) {
        timer.setState(new RunningState());
        timer.startCountdown();
    }

    public void reset(TimerManager timer) {
        timer.stopCountdown();
        timer.restoreOriginalDuration();
        timer.setState(new IdleState());
    }

    private IllegalStateException invalidAction() {
        return new IllegalStateException("INVALID_ACTION");
    }
}
