package com.example.pomodoro.application;

import com.example.pomodoro.domain.TimerManager;

public class StartCommand implements TimerCommand {
    private final TimerManager timer;
    public StartCommand(TimerManager timer) {
        this.timer = timer;
    }
    public void execute() {
        timer.start();
    }
}
