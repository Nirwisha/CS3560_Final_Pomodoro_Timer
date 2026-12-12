package com.example.pomodoro.domain;

public class FocusSession implements SessionStrategy {
    @Override
    public int getDurationMinutes() {
        return 25;
    }

    @Override
    public String getCompletionMessage() {
        return "Focus session complete!";
    }
}
