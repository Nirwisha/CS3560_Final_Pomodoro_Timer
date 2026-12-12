package com.example.pomodoro.domain;

public class RunningState implements TimerState {
    public void start(TimerManager timer) { throw invalidAction(); }

    public void pause(TimerManager timer) {
        timer.stopCountdown();
        timer.setState(new PausedState());
    }

    public void resume(TimerManager timer) { throw invalidAction(); }

    public void reset(TimerManager timer) {
        timer.stopCountdown();
        timer.restoreOriginalDuration();
        timer.setState(new IdleState());
    }

    private IllegalStateException invalidAction() {
        return new IllegalStateException("INVALID_ACTION");
    }
}
