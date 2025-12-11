package entity;

import entity.observer.DirectionObserver;
import entity.state.SnakeAliveState;
import entity.state.SnakeDiedState;

import java.util.ArrayList;
import java.util.List;

public class Snake implements DirectionObserver {
    private final List<Position> positionList = new ArrayList<>();
    private Direction direction = Direction.RIGHT;
    private SnakeState snakeState = new SnakeAliveState();

    public Snake(Position start) {
        positionList.add(start);
        positionList.add(new Position(start.getRow(), start.getColumn() - 1));
        positionList.add(new Position(start.getRow(), start.getColumn() - 2));
    }

    public List<Position> getBody() {
        return positionList;
    }

    public Position getHead() {
        return positionList.get(0);
    }

    public Direction getDirection() {
        return direction;
    }

    public boolean isAlive() {
        return snakeState.isAlive();
    }

    public void die() {
        snakeState = new SnakeDiedState();
    }

    public void move(boolean grow) {
        Position newHead = getNextPosition();
        positionList.add(0, newHead);
        if (!grow) positionList.remove(positionList.size() - 1);
    }

    private Position getNextPosition() {
        Position head = getHead().copy();
        switch (direction) {
            case UP -> head.setRow(head.getRow() - 1);
            case DOWN -> head.setRow(head.getRow() + 1);
            case LEFT -> head.setColumn(head.getColumn() - 1);
            case RIGHT -> head.setColumn(head.getColumn() + 1);
        }
        return head;
    }

    public boolean checkSelfCollision() {
        Position head = getHead();
        for (int i = 1; i < positionList.size(); i++) {
            if (head.equals(positionList.get(i))) return true;
        }
        return false;
    }

    @Override
    public void onDirectionChanged(Direction newDirection) {
        // Empêche le serpent de faire demi-tour
        if ((direction == Direction.UP && newDirection != Direction.DOWN) ||
                (direction == Direction.DOWN && newDirection != Direction.UP) ||
                (direction == Direction.LEFT && newDirection != Direction.RIGHT) ||
                (direction == Direction.RIGHT && newDirection != Direction.LEFT)) {
            direction = newDirection;
        }
    }
}
