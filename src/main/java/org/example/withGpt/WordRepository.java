package org.example.withGpt;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Random;

public class WordRepository {
    private static final String DEFAULT_WORD = "программирование";
    private static final String WORDS_FILE_PATH = "src/main/resources/words.txt";

    public String getRandomWord() {
        try {
            List<String> lines = Files.readAllLines(Paths.get(WORDS_FILE_PATH));
            if (lines == null || lines.isEmpty()) {
                return DEFAULT_WORD;
            }
            return lines.get(new Random().nextInt(lines.size())).toLowerCase();
        } catch (IOException e) {
            System.err.println("Ошибка чтения файла со словами: " + e.getMessage());
            return DEFAULT_WORD;
        }
    }

    public boolean isValidWord(String word) {
        return word != null && !word.trim().isEmpty() && word.matches("[а-яёА-ЯЁ]+");
    }
}
