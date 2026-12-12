package com.example.pomodoro.presentation;

import com.example.pomodoro.application.PomodoroFacade;
import com.example.pomodoro.infrastructure.NotificationObserver;
import java.util.Scanner;

public class Driver {
    public static void main(String[] args) {
        PomodoroFacade facade = new PomodoroFacade();
        facade.addObserver(new NotificationObserver());
        displayMenu();
        runApplication(facade);
    }

    private static void displayMenu() {
        System.out.println("\033[1mPomodoro Timer\033[0m");
        System.out.println("Select Session:");
        System.out.println("  focus       (25 minutes)");
        System.out.println("  short break (5 minutes)");
        System.out.println("  long break  (15 minutes)");
    }

    private static void runApplication(PomodoroFacade facade) {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean applicationRunning = true;
            while (applicationRunning && scanner.hasNextLine()) {
                System.out.print("> ");
                applicationRunning = processCommand(scanner.nextLine().trim(), facade);
            }
        }
    }

    private static boolean processCommand(String command, PomodoroFacade facade) {
         if (command.isBlank()) {
            return true;
        }
        String[] commandParts = command.split("\\s+", 2);

        try {
            switch (commandParts[0].toLowerCase()) {
                case "focus" -> selectSession(facade, "focus");
                case "short" -> {
                    requireBreakCommand(commandParts);
                    selectSession(facade, "short break");
                }
                case "long" -> {
                    requireBreakCommand(commandParts);
                    selectSession(facade, "long break");
                }
                case "select" -> {
                    if (commandParts.length < 2) {
                        throw new IllegalArgumentException("SESSION_NOT_FOUND");
                    }
                    selectSession(facade, commandParts[1]);
                }
                case "start" -> {
                    facade.start();
                    System.out.println("Timer started. Type pause, resume, reset, status, or exit.");
                }
                case "pause" -> {
                    facade.pause();
                    System.out.println("Timer paused: " + facade.getFormattedRemainingTime()
                            + ". Type 'resume' to continue timer.");
                }
                case "resume" -> {
                    facade.resume();
                    System.out.println("Timer resumed.");
                }
                case "reset" -> {
                    facade.reset();
                    System.out.println("Timer reset: " + facade.getFormattedRemainingTime() + ".");
                }
                case "status" -> System.out.println(facade.getStateName()
                        + ", remaining: " + facade.getFormattedRemainingTime());
                case "exit" -> { return false; }
                default -> throw new IllegalStateException("INVALID_ACTION");
            }
        } catch (IllegalArgumentException | IllegalStateException exception) {
            System.out.println("Error: " + exception.getMessage());
        }
        return true;
    }

    private static void requireBreakCommand(String[] commandParts) {
        if (commandParts.length < 2 || !commandParts[1].equalsIgnoreCase("break")) {
            throw new IllegalArgumentException("SESSION_NOT_FOUND");
        }
    }

    private static void selectSession(PomodoroFacade facade, String sessionType) {
        facade.selectSession(sessionType);
        String displayName = switch (sessionType.toLowerCase()) {
            case "focus" -> "Focus";
            case "short break" -> "Short Break";
            case "long break" -> "Long Break";
            default -> sessionType;
        };
        System.out.println("Selected session: " + displayName + " ("
                + facade.getFormattedOriginalDuration()
                + "). Type start to start the timer.");
    }
}
