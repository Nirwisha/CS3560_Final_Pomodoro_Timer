package com.example.pomodoro.infrastructure;

import com.example.pomodoro.domain.TimerObserver;

public class NotificationObserver implements TimerObserver {
    public void update(String message) {
        System.out.println(message); 
    }
}
