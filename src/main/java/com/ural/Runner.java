package com.ural;

import static com.ural.LaunchParameters.DINNER_DURATION_IN_MS;
import static com.ural.LaunchParameters.PHILOSOPHERS_COUNT;

public class Runner {
    private static final int phCount = PHILOSOPHERS_COUNT.getValue();

    protected static Thread[] threads = new Thread[phCount];

    public static void main(String[] args) {
        System.out.println(System.nanoTime() + ": Dinner is started");
        System.out.println("Designations: O = THINKING, - = HUNGRY, X = EATING\n");

        Fork[] forks = new Fork[phCount];
        for (int i = 0; i < forks.length; i++) {
            forks[i] = new Fork(i);
        }

        Philosopher[] philosophers = new Philosopher[phCount];
        State state = new State(phCount);

        for (int i = 0; i < philosophers.length; i++) {
            Fork left = forks[i];
            Fork right = forks[(i + 1) % forks.length];

            // Философ всегда берет вилку с меньшим ID первой.
            if (left.getId() < right.getId()) {
                philosophers[i] = new Philosopher(i, left, right, state);
            } else {
                philosophers[i] = new Philosopher(i, right, left, state);
            }
            threads[i] = new Thread(philosophers[i], "Philosopher " + (i + 1));
        }

        for (Thread thread : threads) {
            thread.start();
        }

        waitMillis(DINNER_DURATION_IN_MS.getValue());

        stopPhilosophers(philosophers);
        stopThreads(threads);

        System.out.println("\n" + System.nanoTime() + ": Dinner is finished");
        printStats(philosophers);
    }

    private static void waitMillis(long millis) {
        if (millis <= 0) return;
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static void stopThreads(Thread[] threads) {
        for (Thread thread : threads) {
            if (thread != null && !thread.isInterrupted()) {
                thread.interrupt();
            }
        }
        waitMillis(100);
    }

    private static void stopPhilosophers(Philosopher[] philosophers) {
        for (Philosopher philosopher : philosophers) {
            if (!philosopher.stopped.get()) {
                philosopher.stop();
            }
        }
        waitMillis(200);
    }

    private static void printStats(Philosopher[] philosophers) {
        int totalCount = 0;
        for (Philosopher philosopher : philosophers) {
            totalCount += philosopher.eatCount.intValue();
        }
        if (totalCount > 0) {
            System.out.println("\nEating stats:");
            System.out.println("Total meals: " + totalCount);
            for (int i = 0; i < philosophers.length; i++) {
                System.out.printf("Philosopher %d: %.2f%%%n", (i + 1), (100.0 * philosophers[i].eatCount.intValue() / totalCount));
            }
        }
    }
}
