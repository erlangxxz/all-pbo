package QuisPertemuan12.Quis2;

import java.util.Scanner;

public class Main {


    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        kendaraan kendaraan = null;
        int jam;
        int total;

        boolean berhasil = false;

        while (!berhasil) {

            System.out.println("\n===== PROGRAM BIAYA PARKIR =====");

            System.out.println("1. Motor");
            System.out.println("2. Mobil");
            System.out.println("3. Bus");

            try {

                System.out.print("Pilih jenis kendaraan: ");
                int pilihan = input.nextInt();

                if (pilihan == 1) {

                    kendaraan = new motor();

                } else if (pilihan == 2) {

                    kendaraan = new mobil();

                } else if (pilihan == 3) {

                    kendaraan = new bus();

                } else {

                    throw new IllegalArgumentException(
                        "Pilihan kendaraan tidak tersedia!"
                    );
                }

                System.out.print("Masukkan lama parkir: ");
                jam = input.nextInt();

                if (jam <= 0) {

                    throw new IllegalArgumentException(
                        "Lama parkir harus lebih dari 0."
                    );
                }

                total = kendaraan.hitungBiaya(jam);

                System.out.println("\n===== STRUK PARKIR =====");

                System.out.println("Jenis kendaraan : " + kendaraan.jenisKendaraan);
                System.out.println("Tarif per jam   : Rp" + kendaraan.tarif);
                System.out.println("Lama parkir     : " + jam + " jam");
                System.out.println("Total biaya     : Rp" + total);

                berhasil = true;

            } catch (java.util.InputMismatchException e) {

                System.out.println("Input harus berupa angka!");
                input.nextLine();

            } catch (IllegalArgumentException e) {

                System.out.println(e.getMessage());

            } finally {

                System.out.println("Proses pengecekan parkir selesai.");

                if (!berhasil) {
                    System.out.println("Silakan masukkan kembali data.");
                }
            }
        }

        input.close();
    }
}
