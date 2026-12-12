package com.example.pomodoro.domain;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final class TimerManager {
    private static final int SECONDS_PER_MINUTE = 60;
    private static final TimerManager INSTANCE = new TimerManager();
    private final List<TimerObserver> observers = new CopyOnWriteArrayList<>();
    private final ScheduledExecutorService scheduler =
        Executors.newSingleThreadScheduledExecutor(task -> {
            Thread thread = new Thread(task, "pomodoro-countdown");
            thread.setDaemon(true);
            return thread;
        });
    private TimerState state = new IdleState();
    private SessionStrategy session;
    private int originalDurationMinutes;
    private int remainingTimeSeconds;
    private ScheduledFuture<?> countdownTask;

    private TimerManager() { }

    public static TimerManager getInstance() {
        return INSTANCE; 
    }

    public synchronized void setSession(SessionStrategy session) {
        if (state instanceof RunningState || state instanceof PausedState) {
            throw new IllegalStateException("INVALID_ACTION");
        }
        this.session = session;
        this.originalDurationMinutes = session.getDurationMinutes();
        this.remainingTimeSeconds = originalDurationMinutes * SECONDS_PER_MINUTE;
        this.state = new IdleState();
    }

    public synchronized void start() { 
        state.start(this); 
    }

    public synchronized void pause() {
        state.pause(this); 
    }
    public synchronized void resume() {
        state.resume(this); 
    }
    
    public synchronized void reset() {
        state.reset(this);
    }

    /** Advances the timer by one second; useful for fast countdown tests. */
    public synchronized void tick() {
        if (!(state instanceof RunningState)) {
            return;
        }
        if (remainingTimeSeconds > 0) {
            remainingTimeSeconds--;
        }
        if (remainingTimeSeconds == 0) {
            completeSession();
        } else if (remainingTimeSeconds % SECONDS_PER_MINUTE == 0) {
            notifyObservers("Remaining time: " + formatTime(remainingTimeSeconds));
        }
    }

    public synchronized int getRemainingTime() {
        return remainingTimeSeconds; 
    }
    public synchronized int getDurationMinutes() {
        return originalDurationMinutes; 
    }
    public synchronized String getFormattedOriginalDuration() {
        return formatTime(originalDurationMinutes * SECONDS_PER_MINUTE);
    }
    public synchronized TimerState getState() {
        return state;
    }
    public synchronized SessionStrategy getSession() {
        return session;
    }

    public void addObserver(TimerObserver observer) {
        observers.add(observer);
    }
    public void removeObserver(TimerObserver observer) {
        observers.remove(observer);
    }

    public synchronized void setRemainingTimeForTesting(int remainingTimeSeconds) {
        if (remainingTimeSeconds < 0) {
            throw new IllegalArgumentException("Remaining time cannot be negative");
        }
        this.remainingTimeSeconds = remainingTimeSeconds;
    }

    synchronized void requireSession() {
        if (session == null) {
            throw new IllegalStateException("INVALID_ACTION");
        }
    }

    synchronized void setState(TimerState state) {
        this.state = state;
    }

    synchronized void restoreOriginalDuration() {
        remainingTimeSeconds = originalDurationMinutes * SECONDS_PER_MINUTE;
    }

    synchronized void resetToIdle() {
        stopCountdown();
        restoreOriginalDuration();
        setState(new IdleState());
    }

    synchronized void startCountdown() {
        stopCountdown();
        notifyObservers("Remaining time: " + formatTime(remainingTimeSeconds));
        countdownTask = scheduler.scheduleAtFixedRate(this::tick, 1, 1, TimeUnit.SECONDS);
    }

    synchronized void stopCountdown() {
        if (countdownTask != null) {
            countdownTask.cancel(false);
            countdownTask = null;
        }
    }

    private void completeSession() {
        stopCountdown();
        String message = session.getCompletionMessage();
        notifyObservers(message);
        state = new IdleState();
    }

    private void notifyObservers(String message) {
        for (TimerObserver observer : observers) {
            observer.update(message);
        }
    }

    public static String formatTime(int totalSeconds) {
        int minutes = totalSeconds / SECONDS_PER_MINUTE;
        int seconds = totalSeconds % SECONDS_PER_MINUTE;
        return String.format("%02d:%02d", minutes, seconds);
    }
}
