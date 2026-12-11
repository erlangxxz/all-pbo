
package barbershop;

public abstract class Pelanggan {

    // Encapsulation
    private String nama;

    public Pelanggan(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    // Polymorphism: method akan di-override subclass
    public abstract void tampilkanInfo();
}
