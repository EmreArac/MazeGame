package com.example.mazegame;

public class MazeData {

    public static final int LEFT  = 1;
    public static final int RIGHT = 2;
    public static final int UP    = 4;
    public static final int DOWN  = 8;
    public static final int START_MARKER = 16;

    public static final int[][] MAZE = {
            {26,  8, 10,  9},
            {28,  1,  0, 12},
            {14, 10,  9, 13},
            { 6,  5,  6,  5}
    };

    public static final int ROWS = MAZE.length;
    public static final int COLS = MAZE[0].length;

    public static int[] findStartRoom() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if ((MAZE[r][c] & START_MARKER) != 0) {
                    return new int[]{r, c};
                }
            }
        }
        return new int[]{0, 0};
    }

    public static int getDoors(int row, int col) {
        return MAZE[row][col] & ~START_MARKER;
    }

    public static boolean canMove(int row, int col, int direction) {
        if ((getDoors(row, col) & direction) == 0) return false;
        int newRow = row + rowDelta(direction);
        int newCol = col + colDelta(direction);
        return newRow >= 0 && newRow < ROWS && newCol >= 0 && newCol < COLS;
    }

    public static int rowDelta(int dir) {
        if (dir == UP)   return -1;
        if (dir == DOWN) return  1;
        return 0;
    }

    public static int colDelta(int dir) {
        if (dir == LEFT)  return -1;
        if (dir == RIGHT) return  1;
        return 0;
    }

    public static boolean isEndRoom(int row, int col) {
        return MAZE[row][col] == 0;
    }
}