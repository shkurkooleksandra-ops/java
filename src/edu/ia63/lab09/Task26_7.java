package edu.ia63.lab09;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class Task26_7 {

    static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.out.println("Використання: Task26_7 <шлях до файлу>");
            return;
        }
        System.out.println(checkSum(args[0]));
    }

    public static byte checkSum(String filename) throws IOException {
        if (filename == null) {
            throw new NullPointerException("Ім'я файлу не може бути null");
        }
        if (filename.isEmpty()) {
            throw new IllegalArgumentException("Ім'я файлу не може бути порожнім");
        }

        byte[] buffer = new byte[1024];
        byte checksum = 0;
        try (InputStream is = new FileInputStream(filename)) {
            int actualReads;
            while ((actualReads = is.read(buffer)) != -1) {
                checksum = checkSum(checksum, buffer, actualReads);
            }
        }
        return checksum;
    }

    private static byte checkSum(byte currentCheckSum, byte[] chunk, int length) {
        byte checkSum = currentCheckSum;
        for (int i = 0; i < length; i++) {
            checkSum ^= chunk[i];
        }
        return checkSum;
    }
}
