package com.example.pomodoro.domain;

public class LongBreakSession implements SessionStrategy {
    @Override
    public int getDurationMinutes() {
        return 15;
    }

    @Override
    public String getCompletionMessage() {
        return "Long break complete!";
    }
}
