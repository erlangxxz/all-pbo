package pertemuan08;

public class Main {
    
    public static void main(String[] args) {

        PelangganBarbershop pelanggan =
            new PelangganBarbershop(
                "Erlang",
                20,
                "Potong Rambut",
                25000
            );

        System.out.println("=== DATA PELANGGAN BARBERSHOP ===");

        pelanggan.tampilkanLayanan();
    }
}
