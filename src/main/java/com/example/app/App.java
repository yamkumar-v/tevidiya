package com.example.app;

public class App {

    public static int add(int a, int b) {
        return a + b;
    }

    public static boolean isEven(int n) {
        return n % 2 == 0;
    }

    public static void main(String[] args) {
        System.out.println("Addition: " + add(5, 3));
        System.out.println("Is 4 Even? " + isEven(4));
    }
}