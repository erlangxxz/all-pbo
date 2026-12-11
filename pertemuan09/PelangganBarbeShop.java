package pertemuan09;

public class PelangganBarbeShop extends pelanggan {

    protected String layanan;

    public PelangganBarbeShop(
        String nama, int umur, String layanan
    ) {
        super(nama, umur);
        this.layanan = layanan;
    }

    public void tampilkanLayanan() {
        System.out.println("Layanan: " + layanan);
    }
}