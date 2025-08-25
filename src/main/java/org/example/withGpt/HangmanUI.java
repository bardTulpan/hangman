package org.example.withGpt;

import java.util.List;

public class HangmanUI {

    private static final String[] HANGMAN_STAGES = {
            """
          +---+
          |   |
              |
              |
              |
              |
        =========
        """,
            """
          +---+
          |   |
          O   |
              |
              |
              |
        =========
        """,
            """
          +---+
          |   |
          O   |
          |   |
              |
              |
        =========
        """,
            """
          +---+
          |   |
          O   |
         /|   |
              |
              |
        =========
        """,
            """
          +---+
          |   |
          O   |
         /|\\  |
              |
              |
        =========
        """,
            """
          +---+
          |   |
          O   |
         /|\\  |
         /    |
              |
        =========
        """,
            """
          +---+
          |   |
          O   |
         /|\\  |
         / \\  |
              |
        =========
        """
    };

    public void displayHangman(int attemptsLeft, int maxAttempts) {
        int stageIndex = maxAttempts - attemptsLeft;
        System.out.println(HANGMAN_STAGES[stageIndex]);
        System.out.println("Осталось попыток: " + attemptsLeft + "из" + maxAttempts);
    }

    public void displayWordProgress(String word, List<Character> guessedLetters) {
        StringBuilder progress = new StringBuilder();

        for (char letter : word.toCharArray()) {
            if (guessedLetters.contains(Character.toLowerCase(letter))) {
                progress.append(letter);
            } else {
                progress.append('*');
            }
            progress.append(' ');
        }

        System.out.println("Слово: " + progress.toString().trim());
    }

    public void displayGameStatus(GameState state, String word) {
        System.out.println("\n" + "=".repeat(40));
        System.out.println(state.getMessage());
        if (state == GameState.LOST) {
            System.out.println("Загаданное слово: " + word);
        }
        System.out.println("=".repeat(40));
    }

    public void displayUsedLetters(List<Character> usedLetters) {
        if (!usedLetters.isEmpty()) {
            System.out.println("Использованные буквы: " + usedLetters);
        }
    }

    public void displayWelcomeMessage() {
        System.out.println("🎮 Добро пожаловать в игру 'Виселица'!");
        System.out.println("Угадайте слово по буквам. У вас есть 6 попыток.");
    }

    public void displayInputPrompt() {
        System.out.print("\nВведите букву или 'exit' для выхода: ");
    }

    public void displayInvalidInputMessage() {
        System.out.println("❌ Пожалуйста, введите одну букву!");
    }

    public void displayAlreadyUsedMessage(char letter) {
        System.out.println("❌ Вы уже использовали букву '" + letter + "'!");
    }

}
