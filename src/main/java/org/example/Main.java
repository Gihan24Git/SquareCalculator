package org.example;

public class Main {

    public static int square(int number) {
        return number * number;
    }

    public static void main(String[] args) {
        int value = 5;
        System.out.println("Square of " + value + " is " + square(value));
    }
}
