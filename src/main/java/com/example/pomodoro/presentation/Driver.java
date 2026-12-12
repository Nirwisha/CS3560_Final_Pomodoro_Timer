package com.example.pomodoro.presentation;

import com.example.pomodoro.application.PomodoroFacade;
import com.example.pomodoro.domain.TimerManager;
import com.example.pomodoro.infrastructure.NotificationObserver;
import java.util.Scanner;

public class Driver {
    public static void main(String[] args) {
        PomodoroFacade facade = new PomodoroFacade();
        TimerManager timer = facade.getTimerManager();
        timer.addObserver(new NotificationObserver());
        Scanner scanner = new Scanner(System.in);
        System.out.println("\033[1mPomodoro Timer\033[0m");
        System.out.println("Select Session:");
        System.out.println("  focus       (25:00)");
        System.out.println("  short break (05:00)");
        System.out.println("  long break  (15:00)");
        boolean running = true;
        while (running && scanner.hasNextLine()) {
            System.out.print("> ");
            String command = scanner.nextLine().trim();
            String[] input = command.split("\\s+", 2);
            if (input.length == 0 || input[0].isBlank()) continue;
            try {
                switch (input[0].toLowerCase()) {
                    case "focus" -> selectSession(facade, timer, "focus");
                    case "short" -> {
                        if (input.length < 2 || !input[1].equalsIgnoreCase("break")) {
                            throw new IllegalArgumentException("SESSION_NOT_FOUND");
                        }
                        selectSession(facade, timer, "short break");
                    }
                    case "long" -> {
                        if (input.length < 2 || !input[1].equalsIgnoreCase("break")) {
                            throw new IllegalArgumentException("SESSION_NOT_FOUND");
                        }
                        selectSession(facade, timer, "long break");
                    }
                    case "select" -> {
                        if (input.length < 2) throw new IllegalArgumentException("SESSION_NOT_FOUND");
                        selectSession(facade, timer, input[1]);
                    }
                    case "start" -> {
                        facade.start();
                        System.out.println("Timer started. Type pause, resume, reset, status, or exit.");
                    }
                    case "pause" -> {
                        facade.pause();
                        System.out.println("Timer paused: "
                                + TimerManager.formatTime(timer.getRemainingTime())
                                + ". Type 'resume' to continue timer.");
                    }
                    case "resume" -> {
                        facade.resume();
                        System.out.println("Timer resumed.");
                    }
                    case "reset" -> {
                        facade.reset();
                        System.out.println("Timer reset: "
                                + TimerManager.formatTime(timer.getRemainingTime()) + ".");
                    }
                    case "status" -> System.out.println(timer.getState().getClass().getSimpleName()
                            + ", remaining: " + TimerManager.formatTime(timer.getRemainingTime()));
                    case "exit" -> running = false;
                    default -> throw new IllegalStateException("INVALID_ACTION");
                }
            } catch (IllegalArgumentException | IllegalStateException exception) {
                System.out.println("Error: " + exception.getMessage());
            }
        }
    }

    private static void selectSession(PomodoroFacade facade, TimerManager timer, String sessionType) {
        facade.selectSession(sessionType);
        String displayName = switch (sessionType.toLowerCase()) {
            case "focus" -> "Focus";
            case "short break" -> "Short Break";
            case "long break" -> "Long Break";
            default -> sessionType;
        };
        System.out.println("Selected session: " + displayName + " ("
                + TimerManager.formatTime(timer.getDuration() * 60)
                + "). Type start to start the timer.");
    }
}
