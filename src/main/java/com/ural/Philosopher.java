package com.ural;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

import static com.ural.LaunchParameters.*;

public class Philosopher implements Runnable {
    private final int id;
    private final Fork firstFork;
    private final Fork secondFork;
    private final State state;

    public final AtomicBoolean stopped = new AtomicBoolean(false);
    public final AtomicInteger eatCount = new AtomicInteger(0);

    public Philosopher(int id, Fork firstFork, Fork secondFork, State state) {
        this.id = id;
        this.state = state;
        this.firstFork = firstFork;
        this.secondFork = secondFork;
    }

    @Override
    public void run() {
        try {
            while (!stopped.get()) {
                think();
                takeForks();
                eat();
                putForks();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void stop() {
        stopped.set(true);
    }

    private void think() throws InterruptedException {
        state.setState(id, State.PhilosopherState.THINKING);
        if (MAX_WAIT_MS.getValue() > 0) {
            Thread.sleep(getRandomInt());
        }
    }

    private void takeForks() throws InterruptedException {
        state.setState(id, State.PhilosopherState.HUNGRY);
        firstFork.take(id);
        secondFork.take(id);
        state.setState(id, State.PhilosopherState.EATING);
    }

    private void eat() throws InterruptedException {
        if (MAX_WAIT_MS.getValue() > 0) {
            Thread.sleep(getRandomInt());
        }
        eatCount.incrementAndGet();
    }

    private void putForks() {
        secondFork.put(id);
        firstFork.put(id);
    }

    private int getRandomInt() {
        return (int) (Math.random() * MAX_WAIT_MS.getValue());
    }
}
