package entity.commands;

import entity.Command;
import entity.Direction;
import entity.observer.DirectionSubject;

public class MoveDown implements Command {
    private final DirectionSubject directionSubject;

    public MoveDown(DirectionSubject directionSubject) {
        this.directionSubject = directionSubject;
    }

    @Override
    public void execute() {
        directionSubject.setDirection(Direction.DOWN);
    }
}
