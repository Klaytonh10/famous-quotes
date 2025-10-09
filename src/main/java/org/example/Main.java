package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] quotes = {"Love is an open door", "Jesus wept", "Tis but only a flesh wound"};

        String yn = "Yes";

        while(true) {
            int index;
            try {
                System.out.println("Pick a number between 1-3");
                index = Integer.parseInt(scanner.nextLine());
                index--;
                System.out.println(quotes[index]);
            } catch(Exception e) {
                System.out.printf("Please select a number between 1-%d :" + e, quotes.length);
            }
            System.out.println("Would you like another quote? (yes or no)");
            yn = scanner.nextLine();
            if (yn.trim().equalsIgnoreCase("no")) {
                break;
            } else continue;
        }
    }
}