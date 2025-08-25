package com.arrays;
public class ArrayExample {
    public static void main(String[] args) {
        // 1D Array
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println("1D Array Elements:");
        for (int n : numbers) {
            System.out.print(n + " ");
        }
        System.out.println();

        // 2D Array
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("2D Array Elements:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}

