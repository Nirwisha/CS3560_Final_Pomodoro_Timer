package com.example.pomodoro.domain;

public final class SessionFactory {
    private SessionFactory() { }

    public static SessionStrategy createSession(String type) {
        if (type == null) {
            throw new IllegalArgumentException("SESSION_NOT_FOUND");
        }
        return switch (type.trim().toLowerCase()) {
            case "focus" -> new FocusSession();
            case "short break", "shortbreak" -> new ShortBreakSession();
            case "long break", "longbreak" -> new LongBreakSession();
            default -> throw new IllegalArgumentException("SESSION_NOT_FOUND");
        };
    }
}
