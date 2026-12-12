package com.example.pomodoro.domain;

public class IdleState implements TimerState {
    @Override
    public void start(TimerManager timer) {
        timer.requireSession();
        timer.setState(new RunningState());
        timer.startCountdown();
    }

    @Override
    public void reset(TimerManager timer) {
        timer.restoreOriginalDuration();
    }
}
