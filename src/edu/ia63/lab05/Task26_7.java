package edu.ia63.lab05;

public class Task26_7 {

    private static int START = 1;
    private static int WORD = 2;
    private static int NON_WORD = 3;


    public static int getWordsCount(String sentence) {
        int counter = 0;
        int state = START;
        if (sentence == null || sentence.isEmpty()) {
            return 0;
        }
        for (char c : sentence.toCharArray()) {
            if (state == START) {
                if (Character.isLetter(c)) {
                    state = WORD;
                }
            } else if (state == WORD) {
                if (Character.isDigit(c)) {
                    state = NON_WORD;
                } else if (Character.isSpaceChar(c)) {
                    counter++;
                    state = START;
                }
            } else if (state == NON_WORD) {
                if (Character.isSpaceChar(c)) {
                    state = START;
                }
            }

        }
        if (state == WORD) {
            counter++;
        }
        return counter;
    }

    static void main() {
        System.out.println(getWordsCount("Hello World"));
        System.out.println(getWordsCount("The user with the nickname koala757677 this month left 3 times more comments than the user with the nickname croco181dile181920 4 months ago"));
    }

    static boolean isWord(String word) {
        for (char c : word.toCharArray()) {
            if (!Character.isLetter(c)) {
                return false;
            }
        }
        return true;
    }

}
