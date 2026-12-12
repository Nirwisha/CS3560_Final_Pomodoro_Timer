package com.example.pomodoro.application;

import com.example.pomodoro.domain.TimerManager;

public class ResetCommand implements TimerCommand {
    private final TimerManager timer;
    public ResetCommand(TimerManager timer) {
        this.timer = timer;
    }
    public void execute() {
        timer.reset();
    }
}
