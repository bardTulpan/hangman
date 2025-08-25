package org.example.withGpt;

import java.util.Scanner;

public class GameController {
    private final HangmanUI ui;
    private final WordRepository wordRepository;
    private final Scanner scanner;

    public GameController(HangmanUI ui, WordRepository wordRepository, Scanner scanner) {
        this.ui = ui;
        this.wordRepository = wordRepository;
        this.scanner = scanner;
    }

    public void startGameSession() {
        ui.displayWelcomeMessage();

        boolean continuePlaying = true;

        while (continuePlaying) {
            playSingleGame();
            continuePlaying = askToPlayAgain();
        }

        System.out.println("Спасибо за игру! До свидания! 👋");
    }

    private void playSingleGame() {
        HangmanGame game = new HangmanGame(wordRepository);
        ui.displayHangman(game.getAttemptsLeft(), game.getMaxAttempts());

        while (game.getGameState() == GameState.PLAYING) {
            ui.displayWordProgress(game.getWord(), game.getGuessedLetters());
            ui.displayUsedLetters(game.getGuessedLetters());
            ui.displayInputPrompt();

            String input = scanner.nextLine().trim();

            if (!game.isValidInput(input)) {
                ui.displayInvalidInputMessage();
                continue;
            }

            if (input.equalsIgnoreCase("exit")) {
                game = new HangmanGame(wordRepository); // Сброс игры
                break;
            }

            char letter = input.charAt(0);

            if (game.isLetterAlreadyUsed(letter)) {
                ui.displayAlreadyUsedMessage(letter);
                continue;
            }

            game.guessLetter(letter);
            ui.displayHangman(game.getAttemptsLeft(), game.getMaxAttempts());
        }

        // Показываем финальное состояние
        ui.displayWordProgress(game.getWord(), game.getGuessedLetters());
        ui.displayGameStatus(game.getGameState(), game.getWord());
    }

    private boolean askToPlayAgain() {
        System.out.print("Хотите сыграть еще раз? (yes/no): ");
        String answer = scanner.nextLine().trim();
        return "yes".equalsIgnoreCase(answer) || "y".equalsIgnoreCase(answer);
    }
}
