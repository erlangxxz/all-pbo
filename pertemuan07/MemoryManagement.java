package pertemuan07;

public class MemoryManagement {

    public static void main(String[] args) {

        // Membuat objek menggunakan new
        Pelanggan pelanggan1 = new Pelanggan ("Erlang");

        System.out.println("Nama: " + pelanggan1.getNama());

        // Menghapus referensi objek
        pelanggan1 = null;

        // Meminta JVM menjalankan Garbage Collector
        System.gc();

        System.out.println("Referensi objek telah dilepas.");
    }
}
