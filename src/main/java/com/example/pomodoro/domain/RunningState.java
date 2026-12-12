package com.example.pomodoro.domain;

public class RunningState implements TimerState {
    @Override
    public void pause(TimerManager timer) {
        timer.stopCountdown();
        timer.setState(new PausedState());
    }

    @Override
    public void reset(TimerManager timer) {
        timer.resetToIdle();
    }
}
