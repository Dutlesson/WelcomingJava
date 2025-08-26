package part2;
/*
 * Nama  : Fiandra Putera Mardani
 * NIM   : 241511043
 * Soal  : 1
*/

import java.util.Scanner;

public class Soal1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int t = in.nextInt(); // jumlah test case

        for (int i = 0; i < t; i++) {
            String num = in.next(); // baca sebagai string
            try {
                long value = Long.parseLong(num);
                System.out.println(value + " can be fitted in:");
                if (value >= Byte.MIN_VALUE && value <= Byte.MAX_VALUE) {
                    System.out.println("* byte");
                }
                if (value >= Short.MIN_VALUE && value <= Short.MAX_VALUE) {
                    System.out.println("* short");
                }
                if (value >= Integer.MIN_VALUE && value <= Integer.MAX_VALUE) {
                    System.out.println("* int");
                }
                if (value >= Long.MIN_VALUE && value <= Long.MAX_VALUE) {
                    System.out.println("* long");
                }
            } catch (NumberFormatException e) {
                System.out.println(num + " can't be fitted anywhere.");
            }
        }

        in.close();
    }
}