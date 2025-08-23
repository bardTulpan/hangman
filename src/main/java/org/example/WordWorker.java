package org.example;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Random;

public class WordWorker {

    public static String getRandomWord() {
        try {
            List<String> lines = Files.readAllLines(Paths.get("src/main/resources/words.txt"));
            int randomNumber = new Random().nextInt(lines.size());
            return lines.get(randomNumber).toLowerCase();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "ERROR";
    }
}
