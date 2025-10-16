package Latihan_Pertemuan_6;

public class Nomor_1b {
    public static void main(String[] args) {
        System.out.println("===== DERET BILANGAN GANJIL DAN GENAP (0–20) =====");

        for (int i = 0; i <= 20; i++) {
            if (i % 2 == 0) {
                System.out.println(i + "  " + " adalah bilangan Genap");
            } else {
                System.out.println(i + "  " + " adalah bilangan Ganjil");
            }
        }
    }
}

