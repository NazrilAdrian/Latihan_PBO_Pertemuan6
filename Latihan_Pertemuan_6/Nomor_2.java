package Latihan_Pertemuan_6;

import java.util.Scanner;

public class Nomor_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== TABEL PERKALIAN n x n ===");
        System.out.print("Masukkan nilai n (maksimal 10): ");
        int n = input.nextInt();

        if (n > 10) {
            System.out.println("Nilai n terlalu besar!!! Maksimal 10.");
        } else {
            System.out.println("\nTabel Perkalian " + n + " x " + n + ":\n");

            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= n; j++) {
                    System.out.print((i * j) + "\t");
                }
                System.out.println();
            }
        }

        input.close();
    }
}
