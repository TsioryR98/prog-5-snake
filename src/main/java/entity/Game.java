package entity;

import entity.commands.MoveDown;
import entity.commands.MoveLeft;
import entity.commands.MoveRight;
import entity.commands.MoveUp;
import entity.observer.DirectionSubject;

import java.io.IOException;

public class Game {
    private Snake snake;
    private Food food;
    private int score = 0;
    private DirectionSubject directionSubject = new DirectionSubject();

    public Game() {
        snake = GameFactory.createSnake();
        food = GameFactory.createFood();
        directionSubject.attach(snake);
    }

    public void start() throws Exception {
        while (snake.isAlive()) {
            handleInput();
            boolean ateFood = snake.getHead().equals(food.getPosition());
            if (ateFood) {
                score++;
                food.respawn();
            }
            snake.move(ateFood);

            if (checkCollisions()) {
                snake.die();
                System.out.println("GAME OVER - SCORE: " + score);
                return;
            }

            render();
            Thread.sleep(Constants.TICK_DELAY);
        }
    }

    private boolean checkCollisions() {
        Position head = snake.getHead();
        if (head.getRow() <= 0 || head.getRow() >= Constants.SCREEN_HEIGHT - 1 ||
                head.getColumn() <= 0 || head.getColumn() >= Constants.SCREEN_WIDTH - 1) {
            return true;
        }
        return snake.checkSelfCollision();
    }

    private void handleInput() throws IOException {
        if (System.in.available() > 0) {
            char c = (char) System.in.read();
            switch (c) {
                case 'w' -> new MoveUp(directionSubject).execute();
                case 's' -> new MoveDown(directionSubject).execute();
                case 'a' -> new MoveLeft(directionSubject).execute();
                case 'd' -> new MoveRight(directionSubject).execute();
            }
        }
    }

    private void render() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < Constants.SCREEN_HEIGHT; i++) {
            for (int j = 0; j < Constants.SCREEN_WIDTH; j++) {
                Position pos = new Position(i, j);
                boolean drawn = false;

                if (pos.equals(food.getPosition())) {
                    sb.append(Constants.FOOD_CHAR);
                    drawn = true;
                }

                for (Position sPos : snake.getBody()) {
                    if (pos.equals(sPos)) {
                        sb.append(Constants.SNAKE_CHAR);
                        drawn = true;
                        break;
                    }
                }

                if (!drawn) {
                    if (i == 0 || j == 0 || i == Constants.SCREEN_HEIGHT - 1 || j == Constants.SCREEN_WIDTH - 1) {
                        sb.append(Constants.WALL_CHAR);
                    } else {
                        sb.append(Constants.EMPTY_CHAR);
                    }
                }
            }
            sb.append("\n");
        }

        System.out.print("\033[H\033[2J");
        System.out.flush();
        System.out.println(sb.toString());
        System.out.println("Score: " + score);
    }

    public static void main(String[] args) throws Exception {
        new Game().start();
    }
}
