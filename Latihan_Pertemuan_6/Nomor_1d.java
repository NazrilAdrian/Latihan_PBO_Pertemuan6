package Latihan_Pertemuan_6;

import java.util.Scanner;

public class Nomor_1d {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("===== LAGU ANAK AYAM TURUN N =====");
        System.out.print("Masukkan jumlah anak ayam (N): ");
        int n = input.nextInt();
        System.out.println();

        for (int i = n; i > 0; i--) {
            if (i > 1) {
                System.out.println("Anak ayam turun " + i + ", mati satu tinggal " + (i - 1));
            } else {
                System.out.println("Anak ayam turun 1, mati satu tinggal induknyaaaa..");
            }
        }

        input.close();
    }
}

