package com.xenius.programs;

public class SudokuValidator {
    static boolean isValid(int[][] grid, int row, int col, int num) {

        for (int i = 0; i < 9; i++) {
            if (grid[row][i] == num)
                return false;

            if (grid[i][col] == num)
                return false;
        }

        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;

        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startCol; j < startCol + 3; j++) {
                if (grid[i][j] == num)
                    return false;
            }
        }

        return true;
    }
    public static void main(String[] args) {
        int[][] grid = {
                {5,3,0,0,7,0,0,0,0},
                {6,0,0,1,9,5,0,0,0},
                {0,9,8,0,0,0,0,6,0},
                {8,0,0,0,6,0,0,0,3},
                {4,0,0,8,0,3,0,0,1},
                {7,0,0,0,2,0,0,0,6},
                {0,6,0,0,0,0,2,8,0},
                {0,0,0,4,1,9,0,0,5},
                {0,0,0,0,8,0,0,7,9}
        };

        int i = 0, j = 2, n = 3;

        if (grid[i][j] != 0) {
            System.out.println("Case 1: Number Already fill");
        } else if (isValid(grid, i, j, n)) {
            System.out.println("Case 2: Number is Valid");
        } else {
            System.out.println("Case 3: Number is invalid");
        }
    }
}


