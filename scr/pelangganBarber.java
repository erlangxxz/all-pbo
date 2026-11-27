package scr;

public class pelangganBarber extends pelanggan {

    protected String layanan;

    public void setLayanan(String layanan) {
        this.layanan = layanan;
    }

    public void tampilkanLayanan() {
        System.out.println("Layanan        : " + layanan);
    }
}