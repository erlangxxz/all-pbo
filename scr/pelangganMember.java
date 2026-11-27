package scr;


public class pelangganMember extends pelangganBarber{

    private double diskon = 0.15;

    public double hitungPembayaran(int harga) {
        return harga - (harga * diskon);
    }

    public void tampilkanDiskon() {
        System.out.println("Diskon Member  : 15%");
    }
}
