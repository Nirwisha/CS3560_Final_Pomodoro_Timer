package com.example.pomodoro.domain;

public class FocusSession implements SessionStrategy {
    public int getDuration() { return 25; }

    public String getCompletionMessage() { return "Focus session complete!"; }
}
