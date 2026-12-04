package pertemuan10;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Hewan[] daftarHewan = new Hewan[3];

        for (int i = 0; i < daftarHewan.length; i++) {

            System.out.println("\n===== INPUT DATA HEWAN =====");

            System.out.println("1. Hewan Berenang");
            System.out.println("2. Hewan Berjalan");
            System.out.println("3. Hewan Terbang");

            System.out.print("Pilih jenis hewan: ");
            int pilihan = input.nextInt();
            input.nextLine();

            System.out.print("Masukkan nama hewan: ");
            String nama = input.nextLine();

            System.out.print("Masukkan habitat: ");
            String habitat = input.nextLine();

            System.out.print("Masukkan umur: ");
            int umur = input.nextInt();

            if (pilihan == 1) {

                input.nextLine();

                System.out.print("Masukkan jenis sirip: ");
                String sirip = input.nextLine();

                daftarHewan[i] =
                    new HewanBerenang(nama, habitat, umur,sirip);

            } else if (pilihan == 2) {

                System.out.print("Masukkan jumlah kaki: ");
                int kaki = input.nextInt();

                daftarHewan[i] =
                    new HewanDarat(nama, habitat, umur, kaki);

            } else if (pilihan == 3) {

                System.out.print("Masukkan bentang sayap: ");
                double sayap = input.nextDouble();

                daftarHewan[i] =
                    new HewanTerbang(nama, habitat, umur, sayap);

            } else {

                System.out.println("Pilihan tidak tersedia!");
                i--;
            }
        }

        System.out.println("\n========== DATA HEWAN ==========");

        for (Hewan h : daftarHewan) {

            h.info();

            h.bergerak();

            System.out.println("--------------------------------");
        }

        input.close();
    }
    
}