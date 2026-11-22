package edu.ia63.lab05;

public class Task26_2 {
    static void main() {
        System.out.println(intToBinaryString(17));
        System.out.println(intToBinaryString(34));
        System.out.println(intToBinaryString2(21));
        System.out.println(intToBinaryString2(64));
    }

    static String intToBinaryString(int i) {
        StringBuilder sb = new StringBuilder();
        while (i > 0) {
            sb.insert(0, (i & 1) == 0 ? '0' : '1');
            i = i >> 1;
        }
        return sb.toString();
    }

    static String intToBinaryString2(int i) {
        String result = "";
        while (i > 0) {
            result = (i & 1) + result;
            i = i >> 1;
        }
        return result;
    }

}
