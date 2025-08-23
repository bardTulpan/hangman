package org.example;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        System.out.println("Привет, играть или выйти");

//        Scanner scanner = new Scanner(System.in);
//        Hangman hangman = new Hangman();
//
//        boolean isGameRunning = true;

//        while(isGameRunning && hangman.counter > 0) {
//            System.out.println("Введи букву: " + hangman.randomWord);
//            String bukva = scanner.nextLine();
//            hangman.listOfCorrectWords.add(bukva);
//
//            if (!hangman.isBukvaExists(bukva)) {
//                System.out.println("нету такой");
//                hangman.counter = hangman.counter - 1;
//                if (hangman.counter > 0) {
//                    hangman.showHangman();
//
//                }
//            } else {
//                System.out.println("Есть такая");
//                hangman.showHangman();
//            }
//
//        }
        Scanner scanner = new Scanner(System.in);
        boolean isGame = true;
        while (isGame) {
            boolean isWinner = Main.startGame();
            if (isWinner) {
                System.out.println("Поздравляю ты выграл! ");
            } else {
                System.out.println("Поздравляю ты are loser");
            }
            System.out.println("Continue yes/no?");
            String answer = scanner.nextLine();
            if (answer == "no") isGame = false;
        }
        System.out.println("exiting...;(");




    }
    public static boolean startGame() {
        Hangman hangman = new Hangman();
        Scanner scanner = new Scanner(System.in);

        while(hangman.counter > 0 && !hangman.isWordKnown()) {
            System.out.println("Введи букву: " + hangman.randomWord);
            String bukva = scanner.nextLine();
            hangman.listOfCorrectWords.add(bukva.toLowerCase());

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

        if (hangman.counter > 0) return true;
        return false;

    }

}