package com.loops;
public class LoopExample {
    public static void main(String[] args) {
        // For loop
        System.out.println("For loop:");
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

        // While loop
        System.out.println("While loop:");
        int j = 1;
        while (j <= 5) {
            System.out.println(j);
            j++;
        }

        // Do-while loop
        System.out.println("Do-While loop:");
        int k = 1;
        do {
            System.out.println(k);
            k++;
        } while (k <= 5);
    }
}


