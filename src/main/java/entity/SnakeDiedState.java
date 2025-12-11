package entity;

public class SnakeDiedState implements SnakeState {
    @Override
    public boolean isAlive() {
        return false;
    }
}
