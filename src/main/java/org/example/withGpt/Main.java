package org.example.withGpt;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        HangmanUI ui = new HangmanUI();
        WordRepository wordRepository = new WordRepository();
        Scanner scanner = new Scanner(System.in);

        GameController controller = new GameController(ui, wordRepository, scanner);

        controller.startGameSession();

        scanner.close();
    }
}
