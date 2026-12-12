package com.example.pomodoro.domain;

public class ShortBreakSession implements SessionStrategy {
    public int getDuration() { return 5; }

    public String getCompletionMessage() { return "Short break complete!"; }
}
