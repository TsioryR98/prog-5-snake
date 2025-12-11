package entity.commands;

import entity.Command;
import entity.Direction;
import entity.observer.DirectionSubject;

public class MoveLeft implements Command {
    private final DirectionSubject directionSubject;

    public MoveLeft(DirectionSubject directionSubject) {
        this.directionSubject = directionSubject;
    }

    @Override
    public void execute() {
        directionSubject.setDirection(Direction.LEFT);
    }
}