package entity.commands;

import entity.Command;
import entity.Direction;
import entity.observer.DirectionSubject;

public class MoveRight implements Command {
    private final DirectionSubject directionSubject;

    public MoveRight(DirectionSubject directionSubject) {
        this.directionSubject = directionSubject;
    }

    @Override
    public void execute() {
        directionSubject.setDirection(Direction.RIGHT);
    }
}
