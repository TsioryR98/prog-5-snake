package entity.state;

import entity.SnakeState;

public class SnakeDiedState implements SnakeState {
    @Override
    public boolean isAlive() {
        return false;
    }
}
