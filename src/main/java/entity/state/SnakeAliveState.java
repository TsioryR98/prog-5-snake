package entity.state;

import entity.SnakeState;

public class SnakeAliveState implements SnakeState {
    @Override
    public boolean isAlive() {
        return true;
    }
}
