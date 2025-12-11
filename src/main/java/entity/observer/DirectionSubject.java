package entity.observer;

import entity.Direction;

import java.util.ArrayList;
import java.util.List;

public class DirectionSubject {
    private final List<DirectionObserver> observers = new ArrayList<>();
    private Direction direction;

    public void attach(DirectionObserver observer) {
        observers.add(observer);
    }

    public void setDirection(Direction newDirection) {
        this.direction = newDirection;
        notifyObservers();
    }

    private void notifyObservers() {
        for (DirectionObserver observer : observers) {
            observer.onDirectionChanged(direction);
        }
    }
}
