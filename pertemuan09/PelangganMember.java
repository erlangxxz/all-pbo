package pertemuan09;

public class PelangganMember extends PelangganBarbeShop {

    double diskon = 0.15;

    public PelangganMember(
        String nama, int umur, String layanan
    ) {
        super(nama, umur, layanan);
    }

    public double hitungPembayaran(int harga) {
        return harga - (harga * diskon);
    }
}