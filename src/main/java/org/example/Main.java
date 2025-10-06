package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] quotes = {"Love is an open door", "Jesus wept", "Tis but only a flesh wound"};

        System.out.println("Pick a number 1-3");
        int index = scanner.nextInt();
        index--;
        System.out.println(quotes[index]);

    }
}