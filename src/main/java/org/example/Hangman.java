package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Hangman {
    private int MAX_ATTEMPTS = 6;
    private List<String> listOfCorrectLetters = new ArrayList<>();

    public int getMAX_ATTEMPTS() {
        return MAX_ATTEMPTS;
    }

    public void setMAX_ATTEMPTS(int MAX_ATTEMPTS) {
        this.MAX_ATTEMPTS = MAX_ATTEMPTS;
    }

    public List<String> getListOfCorrectLetters() {
        return listOfCorrectLetters;
    }

    public void setListOfCorrectLetters(List<String> listOfCorrectLetters) {
        this.listOfCorrectLetters = listOfCorrectLetters;
    }

    public String getRandomWord() {
        return randomWord;
    }

    public void setRandomWord(String randomWord) {
        this.randomWord = randomWord;
    }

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

    private String randomWord;

    public Hangman() {
        randomWord = WordWorker.getRandomWord();
    }

    public void showHangman() {
        if (this.MAX_ATTEMPTS == 6) {
            System.out.println(HANGMAN_STAGES[0]);
            System.out.println("Все попытки на месте)");
        }
        if (this.MAX_ATTEMPTS == 5) {
            System.out.println(HANGMAN_STAGES[1]);
            System.out.println("Осталось 5 попыток");
        } else if(this.MAX_ATTEMPTS == 4) {
            System.out.println(HANGMAN_STAGES[2]);
            System.out.println("Осталось 4 попытки");
        } else if(this.MAX_ATTEMPTS == 3) {
            System.out.println(HANGMAN_STAGES[3]);
            System.out.println("Осталось 3 попытки");
        } else if(this.MAX_ATTEMPTS == 2) {
            System.out.println(HANGMAN_STAGES[4]);
            System.out.println("Осталось 2 попытки");
        } else if(this.MAX_ATTEMPTS == 1) {
            System.out.println(HANGMAN_STAGES[5]);
            System.out.println("Осталось 1 попытки");
        } else if(this.MAX_ATTEMPTS == 0) {
            System.out.println(HANGMAN_STAGES[6]);
            System.out.println("Осталось 0 попыток");
        }
        showCurrentBlureWord();
    }

    public void showCurrentBlureWord() {
        char[] result = new char[randomWord.length()];
        for (int i = 0; i < result.length; i++) {
            result[i] = '*';
        }

        for (int i = 0; i < randomWord.length(); i++) {
            String currentChar = String.valueOf(randomWord.charAt(i));

            for (String letter : listOfCorrectLetters) {
                if (currentChar.equalsIgnoreCase(letter)) {
                    result[i] = randomWord.charAt(i);
                    break;
                }
            }
        }
        System.out.println(result);

    }

    public boolean isLetterExists(String theChar) {
        if (randomWord.contains(theChar) || randomWord.contains(theChar.toUpperCase(Locale.ROOT))) return true;
        return false;
    }

    public boolean isWordKnown() {
        for (char letter : randomWord.toCharArray()) {
            String letterStr = String.valueOf(letter);
            if (!listOfCorrectLetters.contains(letterStr)) {
                return false;
            }
        }
        return true;
    }
}
