package com.example.pomodoro.domain;

public interface TimerState {
    default void start(TimerManager timer) {
        throw new IllegalStateException("INVALID_ACTION");
    }

    default void pause(TimerManager timer) {
        throw new IllegalStateException("INVALID_ACTION");
    }

    default void resume(TimerManager timer) {
        throw new IllegalStateException("INVALID_ACTION");
    }

    void reset(TimerManager timer);
}
