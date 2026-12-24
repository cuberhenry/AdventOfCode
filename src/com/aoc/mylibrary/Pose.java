package com.aoc.mylibrary;

import java.util.Comparator;
import java.util.Objects;

public class Pose {
    public enum Direction {
        NORTH(0, -1),
        EAST(1, 0),
        SOUTH(0, 1),
        WEST(-1, 0);

        public final int dx;
        public final int dy;

        Direction(int dx, int dy) {
            this.dx = dx;
            this.dy = dy;
        }

        public Direction turnRight() {
            return values()[(this.ordinal() + 1) % 4];
        }

        public Direction turnLeft() {
            return values()[(this.ordinal() + 3) % 4];
        }

        public Direction reverse() {
            return values()[(this.ordinal() + 2) % 4];
        }
    }

    private int x = 0;
    private int y = 0;
    private Direction dir = Direction.NORTH;

    public Pose() {}

    public Pose(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Pose(Direction dir) {
        this.dir = dir;
    }

    public Pose(int x, int y, Direction dir) {
        this.x = x;
        this.y = y;
        this.dir = dir;
    }

    public Pose(Pose other) {
        x = other.x;
        y = other.y;
        dir = other.dir;
    }

    public int x() {
        return x;
    }

    public int y() {
        return y;
    }

    public ArrayState getPosition() {
        return new ArrayState(x, y);
    }

    public int getAbsolute() {
        return Math.abs(x) + Math.abs(y);
    }

    public Direction dir() {
        return dir;
    }

    public void move() {
        move(1);
    }

    public void move(int steps) {
        x += steps * dir.dx;
        y += steps * dir.dy;
    }

    public void move(char c) {
        move(c, 1);
    }

    public void move(char c, int steps) {
        Direction original = dir;
        face(c);
        move(steps);
        dir = original;
    }

    public void move(Direction d) {
        Direction original = dir;
        dir = d;
        move();
        dir = original;
    }

    public ArrayState peek(char c) {
        return switch (c) {
            case 'N', 'U', '^' -> new ArrayState(x, y - 1);
            case 'E', 'R', '>' -> new ArrayState(x + 1, y);
            case 'S', 'D', 'v' -> new ArrayState(x, y + 1);
            case 'W', 'L', '<' -> new ArrayState(x - 1, y);
            default -> null;
        };
    }

    public ArrayState peek() {
        return peek(dir);
    }

    public ArrayState peek(Direction d) {
        return peek(d.name().charAt(0));
    }

    public void turnRight() {
        dir = dir.turnRight();
    }

    public void turnLeft() {
        dir = dir.turnLeft();
    }

    public void reverse() {
        dir = dir.reverse();
    }

    public void turn(char c) {
        if (c == 'L') {
            turnLeft();
        } else if (c == 'R') {
            turnRight();
        }
    }

    public void followPath(char c) {
        switch (c) {
            case 'F', '/' -> {
                if (dir == Direction.NORTH) {
                    turnRight();
                } else {
                    turnLeft();
                }
            }
            case '7', '\\' -> {
                if (dir == Direction.NORTH) {
                    turnLeft();
                } else {
                    turnRight();
                }
            }
            case 'L' -> {
                if (dir == Direction.SOUTH) {
                    turnLeft();
                } else {
                    turnRight();
                }
            }
            case 'J' -> {
                if (dir == Direction.SOUTH) {
                    turnRight();
                } else {
                    turnLeft();
                }
            }
        }
        move();
    }

    public void face(char c) {
        switch (c) {
            case 'N', 'U', '^' -> dir = Direction.NORTH;
            case 'E', 'R', '>' -> dir = Direction.EAST;
            case 'S', 'D', 'v' -> dir = Direction.SOUTH;
            case 'W', 'L', '<' -> dir = Direction.WEST;
        }
    }

    public void face(Direction d) {
        dir = d;
    }

    public static final Comparator<Pose> readingOrder = Comparator.comparingInt(Pose::y)
            .thenComparing(Pose::x);

    @Override
    public int hashCode() {
        return Objects.hash(x, y, dir);
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Pose p && x == p.x && y == p.y && dir == p.dir;
    }

    @Override
    public String toString() {
        return getPosition().toString() + " " + dir;
    }
}