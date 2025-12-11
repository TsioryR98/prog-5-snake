package entity;

public class GameFactory {
    public static Snake createSnake() {
        return new Snake(new Position(10, 10));
    }

    public static Food createFood() {
        return new Food();
    }
}
