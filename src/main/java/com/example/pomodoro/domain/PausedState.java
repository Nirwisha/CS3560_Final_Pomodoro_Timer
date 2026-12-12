package com.example.pomodoro.domain;

public class PausedState implements TimerState {
    @Override
    public void resume(TimerManager timer) {
        timer.setState(new RunningState());
        timer.startCountdown();
    }

    @Override
    public void reset(TimerManager timer) {
        timer.resetToIdle();
    }
}
