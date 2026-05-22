package com.ural;

public class State {
    private final int philosophersCount;

    public enum PhilosopherState {
        HUNGRY, EATING, THINKING;
    }

    private final PhilosopherState[] state;

    public State(int philosophersCount) {
        this.philosophersCount = philosophersCount;
        this.state = new PhilosopherState[philosophersCount];
        for (int i = 0; i < philosophersCount; i++) {
            state[i] = PhilosopherState.THINKING;
        }
    }

    // Синхронизация нужна только для корректного вывода в консоль
    public synchronized void setState(int id, PhilosopherState philosopherState) {
        state[id] = philosopherState;
        printState(id);
    }

    private void printState(int id) {
        StringBuilder line = new StringBuilder();
        for (int i = 0; i < philosophersCount; i++) {
            switch (state[i]) {
                case THINKING -> line.append("O ");
                case HUNGRY -> line.append("- ");
                case EATING -> line.append("X ");
            }
        }
        System.out.println(line + "(Philosopher " + (id + 1) + " is " + state[id] + ")");
    }
}
