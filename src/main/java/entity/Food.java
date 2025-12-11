package entity;

import java.util.Random;

public class Food {
    private Position position;
    private final Random random = new Random();

    public Food() {
        respawn();
    }

    public Position getPosition() {
        return position;
    }

    public void respawn() {
        int row = random.nextInt(Constants.SCREEN_HEIGHT - 2) + 1;
        int col = random.nextInt(Constants.SCREEN_WIDTH - 2) + 1;
        position = new Position(row, col);
    }
}
