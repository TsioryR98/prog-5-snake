package entity.observer;

import entity.Direction;

public interface DirectionObserver {
    void onDirectionChanged(Direction newDirection);
}