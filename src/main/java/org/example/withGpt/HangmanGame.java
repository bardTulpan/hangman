package org.example.withGpt;

import java.util.*;

public class HangmanGame {
    private static final int MAX_ATTEMPTS = 6;

    private final String word;
    private final Set<Character> correctLetters;
    private final List<Character> guessedLetters;
    private int attemptsLeft;
    private GameState gameState;
    private final WordRepository wordRepository;

    public HangmanGame(WordRepository wordRepository) {
        this.wordRepository = wordRepository;
        this.word = wordRepository.getRandomWord().toLowerCase();
        this.correctLetters = new HashSet<>();
        this.guessedLetters = new ArrayList<>();
        this.attemptsLeft = MAX_ATTEMPTS;
        this.gameState = GameState.READY;

        initializeCorrectLetters();
    }

    private void initializeCorrectLetters() {
        for (char letter : word.toCharArray()) {
            if (Character.isLetter(letter)) {
                correctLetters.add(Character.toLowerCase(letter));
            }
        }
    }

    public void guessLetter(char letter) {
        letter = Character.toLowerCase(letter);

        if (guessedLetters.contains(letter)) {
            return; // Буква уже использовалась
        }

        guessedLetters.add(letter);
        guessedLetters.sort(Character::compareTo);

        if (correctLetters.contains(letter)) {
            System.out.println("✅ Есть такая буква!");
        } else {
            System.out.println("❌ Нет такой буквы!");
            attemptsLeft--;
        }

        updateGameState();
    }

    private void updateGameState() {
        if (isWordGuessed()) {
            gameState = GameState.WON;
        } else if (attemptsLeft <= 0) {
            gameState = GameState.LOST;
        } else {
            gameState = GameState.PLAYING;
        }
    }

    private boolean isWordGuessed() {
        for (char letter : correctLetters) {
            if (!guessedLetters.contains(letter)) {
                return false;
            }
        }
        return true;
    }

    public boolean isLetterAlreadyUsed(char letter) {
        return guessedLetters.contains(Character.toLowerCase(letter));
    }

    public boolean isValidInput(String input) {
        if (input == null || input.trim().isEmpty()) {
            return false;
        }

        if (input.equalsIgnoreCase("exit")) {
            return true;
        }

        return input.length() == 1 && Character.isLetter(input.charAt(0));
    }

    public String getWord() { return word; }
    public int getAttemptsLeft() { return attemptsLeft; }
    public GameState getGameState() { return gameState; }
    public List<Character> getGuessedLetters() { return Collections.unmodifiableList(guessedLetters); }
    public int getMaxAttempts() { return MAX_ATTEMPTS; }
    public Set<Character> getCorrectLetters() { return Collections.unmodifiableSet(correctLetters);
    }
}
