package com.ural;

import java.util.concurrent.locks.ReentrantLock;

public class Fork {
    private final int id;
    // Fair lock гарантирует справедливость в очереди потоков (защита от голодания)
    private final ReentrantLock lock = new ReentrantLock(true);

    public Fork(int id) {
        this.id = id;
    }

    public void take(int philosopherId) {
        lock.lock(); // Блокирующий вызов защищает от Livelock
        System.out.println(System.nanoTime() + ": Fork " + id + " is taken by Philosopher " + (philosopherId + 1));
    }

    public void put(int philosopherId) {
        System.out.println(System.nanoTime() + ": Fork " + id + " is put by Philosopher " + (philosopherId + 1));
        lock.unlock(); // Освобождение ресурсов
    }

    public int getId() {
        return id;
    }
}
