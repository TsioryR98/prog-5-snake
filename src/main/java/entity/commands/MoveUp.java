package entity.commands;

import entity.Command;
import entity.Direction;
import entity.observer.DirectionSubject;

public class MoveUp implements Command {
    private final DirectionSubject directionSubject;

    public MoveUp(DirectionSubject directionSubject) {
        this.directionSubject = directionSubject;
    }

    @Override
    public void execute() {
        directionSubject.setDirection(Direction.UP);
    }
}