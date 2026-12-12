package com.example.pomodoro.application;

import com.example.pomodoro.domain.TimerManager;

public class PauseCommand implements TimerCommand {
    private final TimerManager timer;
    public PauseCommand(TimerManager timer) {
        this.timer = timer;
    }
    public void execute() {
        timer.pause();
    }
}
