package com.xenius.programs;

public class SeriesSum {
    public static void main(String[] args) {
       // Q2.Write a program in the above project to print the following Series and Sum.
        // 1 8 1 9 2 11 3 14 5 18

        int n = 10;

        int f1 = 1, f2 = 1;
        int second = 8;
        int sum = 0;

        for (int i = 1; i <= n / 2; i++) {

            System.out.print(f1 + " ");
            sum += f1;

            System.out.print(second + " ");
            sum += second;

            int f3 = f1 + f2;
            f1 = f2;
            f2 = f3;

            if (second == 8)
                second = 9;
            else
                second += i;
        }

        System.out.println("\nSum = " + sum);
    }
    }

