package com.example.pomodoro.domain;

public interface TimerState {
    void start(TimerManager timer);
    void pause(TimerManager timer);
    void resume(TimerManager timer);
    void reset(TimerManager timer);
}
