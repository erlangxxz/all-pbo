package scr;

public class pelanggan {

    protected String nama;
    protected int umur;

    public void setNama(String nama){
        this.nama = nama;
    }

    public void setUmur ( int umur){
        this.umur = umur;
    }
    public void tampilkanPelanggan() {
        System.out.println("nama : " + nama);
        System.out.println("umur : " + umur);
    }
}

