package com.example.pomodoro.domain;

public class ShortBreakSession implements SessionStrategy {
    @Override
    public int getDurationMinutes() {
        return 5;
    }

    @Override
    public String getCompletionMessage() {
        return "Short break complete!";
    }
}
