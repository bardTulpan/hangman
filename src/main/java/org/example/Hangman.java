package org.example;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class Hangman {
    public int counter = 6;
    //list of correct bukv
    public List<String> listOfCorrectWords = new ArrayList<>();
    final String[] HANGMAN_STAGES = {
            // 0 ошибок
            "  +---+\n" +
                    "  |   |\n" +
                    "      |\n" +
                    "      |\n" +
                    "      |\n" +
                    "      |\n" +
                    "=========",

            // 1 ошибка
            "  +---+\n" +
                    "  |   |\n" +
                    "  O   |\n" +
                    "      |\n" +
                    "      |\n" +
                    "      |\n" +
                    "=========",

            // 2 ошибки
            "  +---+\n" +
                    "  |   |\n" +
                    "  O   |\n" +
                    "  |   |\n" +
                    "      |\n" +
                    "      |\n" +
                    "=========",

            // 3 ошибки
            "  +---+\n" +
                    "  |   |\n" +
                    "  O   |\n" +
                    " /|   |\n" +
                    "      |\n" +
                    "      |\n" +
                    "=========",

            // 4 ошибки
            "  +---+\n" +
                    "  |   |\n" +
                    "  O   |\n" +
                    " /|\\  |\n" +
                    "      |\n" +
                    "      |\n" +
                    "=========",

            // 5 ошибок
            "  +---+\n" +
                    "  |   |\n" +
                    "  O   |\n" +
                    " /|\\  |\n" +
                    " /    |\n" +
                    "      |\n" +
                    "=========",

            // 6 ошибок - финальная стадия
            "  +---+\n" +
                    "  |   |\n" +
                    "  O   |\n" +
                    " /|\\  |\n" +
                    " / \\  |\n" +
                    "      |\n" +
                    "========="
    };

    public String randomWord;

    public Hangman() {
        randomWord = getRandomWord();
    }

    public void showHangman() {
        if (this.counter == 6) {
            System.out.println(HANGMAN_STAGES[1]);
            System.out.println("Все попытки на месте)");
        }
        if (this.counter == 5) {
            System.out.println(HANGMAN_STAGES[2]);
            System.out.println("Осталось 5 попыток");
        } else if(this.counter == 4) {
            System.out.println(HANGMAN_STAGES[3]);
            System.out.println("Осталось 4 попытки");
        } else if(this.counter == 3) {
            System.out.println(HANGMAN_STAGES[4]);
            System.out.println("Осталось 3 попытки");
        } else if(this.counter == 2) {
            System.out.println(HANGMAN_STAGES[5]);
            System.out.println("Осталось 2 попытки");
        } else if(this.counter == 1) {
            System.out.println(HANGMAN_STAGES[6]);
            System.out.println("Осталось 1 попытки");
        } else if(this.counter == 0) {
            System.out.println(HANGMAN_STAGES[7]);
            System.out.println("Осталось 0 попыток");
        }

        showCurrentBlureWord();
    }

    public void showCurrentBlureWord() {

        char[] result = new char[randomWord.length()];
        for (int i = 0; i < result.length; i++) {
            result[i] = '*';
        }

        // Проверяем каждую букву в слове
        for (int i = 0; i < randomWord.length(); i++) {
            String currentChar = String.valueOf(randomWord.charAt(i));

            // Проверяем, есть ли текущая буква в ArrayList letters
            for (String letter : listOfCorrectWords) {
                // Сравниваем без учета регистра
                if (currentChar.equalsIgnoreCase(letter)) {
                    result[i] = randomWord.charAt(i); // Оставляем букву как есть
                    break; // Прерываем внутренний цикл, если нашли совпадение
                }
            }
        }
        System.out.println(result);

    }

    //сделать отдельный класс
    public String getRandomWord() {
        final int LENGTH_OF_LISTS_OF_WORDS = 196;
        try {
            List<String> lines = Files.readAllLines(Paths.get("src/main/resources/words.txt"));
            int randomNumber = new Random().nextInt(LENGTH_OF_LISTS_OF_WORDS);
            return lines.get(randomNumber).toLowerCase();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return "ERROR";
    }

    public boolean isBukvaExists(String theChar) {
        if (randomWord.contains(theChar) || randomWord.contains(theChar.toUpperCase(Locale.ROOT))) return true;
        return false;
    }

    public boolean isWordKnown() {
        for (char letter : randomWord.toCharArray()) {
            String letterStr = String.valueOf(letter);
            if (!listOfCorrectWords.contains(letterStr)) {
                return false;
            }
        }
        return true;
    }
}
