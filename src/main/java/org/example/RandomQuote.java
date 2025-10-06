package org.example;

import java.util.Scanner;

public class RandomQuote {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] quotes = {"Love is an open door", "Jesus wept", "Tis but only a flesh wound"};

        String yn = "Yes";

        while(true) {
            int index;
            try {
                System.out.println("Here's a random quote");
                int randomIndex = (int)(Math.random() * quotes.length);
                System.out.println(quotes[randomIndex]);
            } catch(Exception e) {
                System.out.println("Error getting quote");
            }
            System.out.println("Would you like another quote? (yes or no)");
            yn = scanner.nextLine();
            if (yn.trim().equalsIgnoreCase("no")) {
                break;
            } else continue;
        }
    }
}
