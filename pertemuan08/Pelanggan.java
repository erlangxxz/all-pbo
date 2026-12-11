package pertemuan08;

public class Pelanggan {

    String nama;
    int umur;

    public Pelanggan(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    public void tampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
    }
}