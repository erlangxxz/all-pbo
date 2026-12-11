package pertemuan09;

public class pelanggan {

    protected String nama;
    protected int umur;

    public pelanggan(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    public void tampilkanData() {
        System.out.println("Nama  : " + nama);
        System.out.println("Umur  : " + umur);
    }
}
