package QuisPertemuan12;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Hewan hewan = null;

        System.out.println("===== PROGRAM SUARA HEWAN =====");

        System.out.println("1. Kucing");
        System.out.println("2. Anjing");

        try {

            System.out.print("Masukkan pilihan: ");
            int pilihan = input.nextInt();

            if (pilihan == 1) {

                hewan = new kucing();

                System.out.println("Hewan yang dipilih: Kucing");

            } else if (pilihan == 2) {

                hewan = new anjing();

                System.out.println("Hewan yang dipilih: Anjing");

            } else {

                System.out.println("Pilihan hewan tidak tersedia!");
            }

            if (hewan != null) {

                System.out.print("Suara hewan: ");
                hewan.bersuara();

            }

        } catch (Exception e) {

            System.out.println("Terjadi kesalahan!");
            System.out.println("Input harus berupa angka.");

        }

        input.close();
    }
}