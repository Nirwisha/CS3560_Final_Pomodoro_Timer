package com.example.pomodoro.application;

import com.example.pomodoro.domain.TimerManager;

public class ResumeCommand implements TimerCommand {
    private final TimerManager timer;
    public ResumeCommand(TimerManager timer) {
        this.timer = timer;
    }
    public void execute() {
        timer.resume(); 
    }
}
