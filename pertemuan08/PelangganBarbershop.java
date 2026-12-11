package pertemuan08;

public class PelangganBarbershop extends Pelanggan {
    String layanan;
    int harga;

    public PelangganBarbershop(
        String nama,
        int umur,
        String layanan,
        int harga
    ) {
        super(nama, umur);

        this.layanan = layanan;
        this.harga = harga;
    }

    public void tampilkanLayanan() {
        tampilkanData();

        System.out.println("Layanan: " + layanan);
        System.out.println("Harga: Rp" + harga);
    }
}
