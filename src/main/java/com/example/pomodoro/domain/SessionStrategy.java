package com.example.pomodoro.domain;

public interface SessionStrategy {
    int getDuration();

    String getCompletionMessage();
}
