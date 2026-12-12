package com.example.pomodoro.domain;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final class TimerManager {
    private static final TimerManager INSTANCE = new TimerManager();
    private final List<TimerObserver> observers = new CopyOnWriteArrayList<>();
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor(r -> {
        Thread thread = new Thread(r, "pomodoro-countdown");
        thread.setDaemon(true);
        return thread;
    });
    private TimerState state = new IdleState();
    private SessionStrategy session;
    private int originalDuration;
    private int remainingTime;
    private ScheduledFuture<?> countdownTask;

    private TimerManager() { }

    public static TimerManager getInstance() { return INSTANCE; }

    public synchronized void setSession(SessionStrategy session) {
        if (state instanceof RunningState || state instanceof PausedState) {
            throw new IllegalStateException("INVALID_ACTION");
        }
        this.session = session;
        this.originalDuration = session.getDuration();
        this.remainingTime = originalDuration * 60;
        this.state = new IdleState();
    }

    public synchronized void start() { state.start(this); }
    public synchronized void pause() { state.pause(this); }
    public synchronized void resume() { state.resume(this); }
    public synchronized void reset() { state.reset(this); }

    /** Advances the timer by one second; useful for fast countdown tests. */
    public synchronized void tick() {
        if (!(state instanceof RunningState)) return;
        if (remainingTime > 0) remainingTime--;
        if (remainingTime == 0) {
            completeSession();
        } else if (remainingTime % 60 == 0) {
            notifyObservers("Remaining time: " + formatTime(remainingTime));
        }
    }

    public synchronized int getRemainingTime() { return remainingTime; }
    public synchronized int getDuration() { return originalDuration; }
    public synchronized TimerState getState() { return state; }
    public synchronized SessionStrategy getSession() { return session; }

    public void addObserver(TimerObserver observer) { observers.add(observer); }
    public void removeObserver(TimerObserver observer) { observers.remove(observer); }

    public synchronized void setRemainingTimeForTesting(int remainingTime) {
        if (remainingTime < 0) throw new IllegalArgumentException("Remaining time cannot be negative");
        this.remainingTime = remainingTime;
    }

    synchronized void requireSession() {
        if (session == null) throw new IllegalStateException("INVALID_ACTION");
    }

    synchronized void setState(TimerState state) { this.state = state; }

    synchronized void restoreOriginalDuration() { remainingTime = originalDuration * 60; }

    synchronized void startCountdown() {
        stopCountdown();
        notifyObservers("Remaining time: " + formatTime(remainingTime));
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
        for (TimerObserver observer : observers) observer.update(message);
    }

    public static String formatTime(int totalSeconds) {
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }
}
