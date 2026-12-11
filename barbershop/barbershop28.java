package barbershop;

import java.util.Scanner;

public class barbershop28 {

    // Pertemuan 2: Tipe data dan variabel
    static Scanner input = new Scanner(System.in);

    static int jumlahPelanggan = 0;
    static int totalPendapatan = 0;

    static final int TOTAL_KURSI = 4;

    static int kursiKosong = TOTAL_KURSI;
    static int pelangganDilayani = 0;

    // Pertemuan 7: Memory Management
    // Array bertipe superclass untuk mendukung polymorphism
    static Pelanggan[] daftarPelanggan =
        new Pelanggan[TOTAL_KURSI];

    public static void main(String[] args) {

        // Pertemuan 3: Control Statement
        int pilihan;

        do {
            tampilkanMenu();

            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            switch (pilihan) {

                case 1:
                    if (kursiKosong == 0) {
                        System.out.println(
                            "Maaf, semua kursi sedang terisi!"
                        );
                        break;
                    }

                    input.nextLine();

                    System.out.print("Nama pelanggan: ");
                    String nama = input.nextLine();

                    tampilkanLayanan(nama);
                    break;

                case 2:
                    tampilkanLaporan();
                    break;

                case 3:
                    selesaikanPelayanan();
                    break;

                case 4:
                    System.out.println(
                        "Terima kasih telah menggunakan Sistem Barbershop!"
                    );
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }

        } while (pilihan != 4);

        input.close();
    }

    // Pertemuan 4: Function dan Parameter
    public static void tampilkanMenu() {

        System.out.println("\n================================");
        System.out.println("       SISTEM BARBERSHOP");
        System.out.println("================================");

        System.out.println("Total kursi     : " + TOTAL_KURSI);
        System.out.println("Kursi kosong    : " + kursiKosong);
        System.out.println("Sedang dilayani : " + pelangganDilayani);

        System.out.println("--------------------------------");
        System.out.println("1. Transaksi Pelanggan");
        System.out.println("2. Laporan Pendapatan");
        System.out.println("3. Selesaikan Pelayanan");
        System.out.println("4. Keluar");

        System.out.println("================================");
    }

    // Pertemuan 4: Method dengan parameter
    public static void tampilkanLayanan(String nama) {

        System.out.println("\n===== PILIH LAYANAN =====");

        System.out.println("1. Potong Rambut - Rp25.000");
        System.out.println("2. Cukur Kumis / Jenggot - Rp7.000");
        System.out.println("3. Cuci Rambut - Rp15.000");
        System.out.println("4. Potong + Cuci - Rp35.000");

        System.out.print("Pilihan layanan: ");

        int pilihan = input.nextInt();

        String layanan;
        int harga;

        switch (pilihan) {

            case 1:
                layanan = pilihKategoriPotongRambut();

                if (layanan == null) {
                    return;
                }

                harga = 25000;
                break;

            case 2:
                layanan = "Cukur Kumis / Jenggot";
                harga = 7000;
                break;

            case 3:
                layanan = "Cuci Rambut";
                harga = 15000;
                break;

            case 4:
                layanan = "Potong + Cuci";
                harga = 35000;
                break;

            default:
                System.out.println("Layanan tidak tersedia.");
                return;
        }

        // Pertemuan 2: Ekspresi dan perhitungan
        double total = hitungPembayaran(harga);

        // Pertemuan 1, 8-9: Membuat objek subclass
        PelangganBarbershop pelanggan =
            new PelangganBarbershop(
                nama, layanan, harga, total
            );

        // Pertemuan 7: Menyimpan referensi objek
        for (int i = 0; i < daftarPelanggan.length; i++) {

            if (daftarPelanggan[i] == null) {
                daftarPelanggan[i] = pelanggan;
                break;
            }
        }

        kursiKosong--;
        pelangganDilayani++;

        jumlahPelanggan++;
        totalPendapatan += (int) total;

        cetakStruk(pelanggan);

        System.out.println(
            "\nKursi kosong sekarang: " + kursiKosong
        );
    }

    public static String pilihKategoriPotongRambut() {

        System.out.println("\n===== KATEGORI PELANGGAN =====");

        System.out.println("1. Anak-anak");
        System.out.println("2. Remaja");
        System.out.println("3. Dewasa");

        System.out.print("Pilih kategori: ");

        int kategori = input.nextInt();

        String jenisPelanggan;

        switch (kategori) {

            case 1:
                jenisPelanggan = "Anak-anak";
                break;

            case 2:
                jenisPelanggan = "Remaja";
                break;

            case 3:
                jenisPelanggan = "Dewasa";
                break;

            default:
                System.out.println("Kategori tidak tersedia.");
                return null;
        }

        System.out.println("\n===== PILIH MODEL POTONG RAMBUT =====");

        System.out.println("1. Potong Botak");
        System.out.println("2. Potong 1 Jari");
        System.out.println("3. Potong 2 Jari");
        System.out.println("4. Potong 3 Jari");

        System.out.print("Pilihan model: ");

        int model = input.nextInt();

        String jenisPotongan;

        switch (model) {

            case 1:
                jenisPotongan = "Potong Botak";
                break;

            case 2:
                jenisPotongan = "Potong 1 Jari";
                break;

            case 3:
                jenisPotongan = "Potong 2 Jari";
                break;

            case 4:
                jenisPotongan = "Potong 3 Jari";
                break;

            default:
                System.out.println(
                    "Model potong rambut tidak tersedia."
                );
                return null;
        }

        return jenisPelanggan + " - " + jenisPotongan;
    }

    // Pertemuan 2: Operasi matematika
    // Pertemuan 4: Parameter dan return value
    public static double hitungPembayaran(int harga) {

        double diskon;

        if (harga >= 35000) {
            diskon = harga * 0.10;

        } else if (harga >= 25000) {
            diskon = harga * 0.05;

        } else {
            diskon = 0;
        }

        return harga - diskon;
    }

    // Pertemuan 10: Polymorphism
    public static void cetakStruk(Pelanggan pelanggan) {

        System.out.println("\n===== STRUK PEMBAYARAN =====");

        pelanggan.tampilkanInfo();

        System.out.println("============================");
    }

    public static void selesaikanPelayanan() {

        if (pelangganDilayani == 0) {
            System.out.println(
                "Tidak ada pelanggan yang sedang dilayani."
            );
            return;
        }

        // Pertemuan 7: Melepaskan referensi objek
        for (int i = 0; i < daftarPelanggan.length; i++) {

            if (daftarPelanggan[i] != null) {

                System.out.println(
                    "Pelanggan selesai: "
                    + daftarPelanggan[i].getNama()
                );

                daftarPelanggan[i] = null;

                // Meminta JVM menjalankan Garbage Collector
                System.gc();

                break;
            }
        }

        pelangganDilayani--;
        kursiKosong++;

        System.out.println("\nPelayanan pelanggan selesai.");
        System.out.println(
            "Kursi kosong sekarang: " + kursiKosong
        );
    }

    public static void tampilkanLaporan() {

        System.out.println("\n===== LAPORAN BARBERSHOP =====");

        System.out.println("Jumlah pelanggan : " + jumlahPelanggan);
        System.out.println("Total pendapatan : Rp" + totalPendapatan);
        System.out.println("Kursi kosong     : " + kursiKosong);
        System.out.println("Sedang dilayani  : " + pelangganDilayani);

        System.out.println("==============================");

        // Pertemuan 10: Polymorphism
        System.out.println("\n===== DAFTAR PELANGGAN AKTIF =====");

        for (int i = 0; i < daftarPelanggan.length; i++) {

            if (daftarPelanggan[i] != null) {

                System.out.println("\nPelanggan ke-" + (i + 1));

                daftarPelanggan[i].tampilkanInfo();
            }
        }
    }
}
