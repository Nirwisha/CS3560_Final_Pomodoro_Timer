package com.example.pomodoro.domain;

public interface SessionStrategy {
    int getDurationMinutes();

    String getCompletionMessage();
}
