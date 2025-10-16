package Latihan_Pertemuan_6;

public class Nomor_1a {
    public static void main(String[] args) {
        System.out.println("===== DERET BILANGAN PRIMA DAN BUKAN PRIMA (0–20) =====");

        for (int i = 0; i <= 20; i++) {
            if (i < 2) {
                System.out.println(i + "  " + " bukan bilangan Prima");
            } else {
                boolean prima = true;
                for (int j = 2; j <= i / 2; j++) {
                    if (i % j == 0) {
                        prima = false;
                        break;
                    }
                }
                if (prima)
                    System.out.println(i + "  " + " adalah bilangan Prima");
                else
                    System.out.println(i + "  " + " bukan bilangan Prima");
            }
        }
    }
}

