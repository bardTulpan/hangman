package org.example;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Привет, играть или выйти");
        String startAdnswer = scanner.nextLine();
        if ("играть".equalsIgnoreCase(startAdnswer)) {

            boolean isGame = true;
            while (isGame) {
                boolean isWinner = Main.startGame();
                if (isWinner) {
                    System.out.println("Поздравляю ты выграл! ");
                } else {
                    System.out.println("Ты проиграл");

                }
                System.out.println("Попробовать ещё раз да/нет?");
                String answer = scanner.nextLine();
                if ("нет".equalsIgnoreCase(answer)) isGame = false;
                if (!"да".equalsIgnoreCase(answer)) {
                    System.out.println("ошибка");
                    break;
                }
            }
            System.out.println("выход...;(");
        } else if ("выйти".equalsIgnoreCase(startAdnswer)){
            System.out.println("Выход");
        } else {
            System.out.println("ОшибкаИ");
        }
    }

    public static boolean startGame() {
        Hangman hangman = new Hangman();
        Scanner scanner = new Scanner(System.in);

        while(hangman.getMAX_ATTEMPTS() > 0 && !hangman.isWordKnown()) {
            System.out.println("Введи букву: ");
            String letter = scanner.nextLine();
            hangman.getListOfCorrectLetters().add(letter.toLowerCase());

            if (!hangman.isLetterExists(letter)) {
                System.out.println("нету такой");
                hangman.setMAX_ATTEMPTS(hangman.getMAX_ATTEMPTS() - 1);
                if (hangman.getMAX_ATTEMPTS() > 0) {
                    hangman.showHangman();
                }
            } else {
                System.out.println("Есть такая");
                hangman.showHangman();
            }
        }

        if (hangman.getMAX_ATTEMPTS() > 0) return true;
        hangman.showHangman();
        return false;

    }

}