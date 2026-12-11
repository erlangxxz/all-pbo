
package barbershop;

public class PelangganBarbershop extends Pelanggan {

    // Encapsulation
    private String layanan;
    private int harga;
    private double total;

    public PelangganBarbershop(
        String nama,
        String layanan,
        int harga,
        double total
    ) {
        super(nama);

        this.layanan = layanan;
        this.harga = harga;
        this.total = total;
    }

    public String getLayanan() {
        return layanan;
    }

    public int getHarga() {
        return harga;
    }

    public double getTotal() {
        return total;
    }

    // Polymorphism: overriding
    @Override
    public void tampilkanInfo() {

        System.out.println("Nama    : " + getNama());
        System.out.println("Layanan : " + layanan);
        System.out.println("Harga   : Rp" + harga);
        System.out.println("Total   : Rp" + (int) total);
    }
}
