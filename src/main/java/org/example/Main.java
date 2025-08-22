package org.example;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        System.out.println("Привет, играть или выйти");
        Scanner scanner = new Scanner(System.in);
        Hangman hangman = new Hangman();

        boolean isGameCountinuing = true;

        while(isGameCountinuing && hangman.counter > 0) {
            System.out.println("Введи букву: a" + hangman.randomWord);
            String bukva = scanner.nextLine();
            hangman.listOfCorrectWords.add(bukva);

            if (!hangman.isBukvaExists(bukva)) {
                System.out.println("нету такой");
                hangman.counter = hangman.counter - 1;
                if (hangman.counter > 0) {
                    hangman.showHangman();

                }
            } else {
                System.out.println("Есть такая");
                hangman.showHangman();
            }

        }

    }
}