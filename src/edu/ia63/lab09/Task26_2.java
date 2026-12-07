package edu.ia63.lab09;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Task26_2 {

    static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.out.println("Використання: Task26_2 <шлях до файлу>");
            return;
        }
        String result = lastShortestString(args[0]);
        System.out.println(result == null ? "Файл порожній" : result);
    }

    public static String lastShortestString(String filename) throws IOException {
        if (filename == null) {
            throw new NullPointerException("Ім'я файлу не може бути null");
        }
        if (filename.isEmpty()) {
            throw new IllegalArgumentException("Ім'я файлу не може бути порожнім");
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            int shortestLineLength = Integer.MAX_VALUE;
            String lastShortestString = null;
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.length() <= shortestLineLength) {
                    shortestLineLength = line.length();
                    lastShortestString = line;
                }
            }
            return lastShortestString;
        }
    }
}
