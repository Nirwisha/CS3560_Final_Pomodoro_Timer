package com.example.pomodoro.domain;

public class LongBreakSession implements SessionStrategy {
    public int getDuration() { return 15; }

    public String getCompletionMessage() { return "Long break complete!"; }
}
