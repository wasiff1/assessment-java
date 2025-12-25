package com.xenius.programs;
public class HourglassSum {
    public static void main(String[] args) {
        int[][] a = {
                {1, 1, 2, 1},
                {1, 1, 4, 1},
                {5, 1, 2, 1},
                {1, 3, 4, 1}
        };

        int r = a.length;
        int c = a[0].length;
        for (int i = 0; i < r - 2; i++) {
            for (int j = 0; j < c - 2; j++) {

                int top    = a[i][j] + a[i][j + 1] + a[i][j + 2];
                int middle = a[i + 1][j + 1];
                int bottom = a[i + 2][j] + a[i + 2][j + 1] + a[i + 2][j + 2];

                System.out.print((top + middle + bottom) + " ");
            }
            System.out.println();
        }
    }
}


