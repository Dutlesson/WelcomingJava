package part2;
/*
 * Nama  : Fiandra Putera Mardani
 * NIM   : 241511043
 * Soal  : 5
*/

import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String A = sc.nextLine().trim();
        String B = sc.nextLine().trim();

        // 1. Jumlah panjang
        System.out.println(A.length() + B.length());

        // 2. Lexicographic compare
        if (A.compareTo(B) > 0) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

        // 3. Kapital huruf pertama
        String capA = A.substring(0,1).toUpperCase() + A.substring(1);
        String capB = B.substring(0,1).toUpperCase() + B.substring(1);
        System.out.println(capA + " " + capB);

        sc.close();
    }
}