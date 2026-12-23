package QuisPertemuan12.Quis2;

public class motor extends kendaraan {
    public motor() {
        this.jenisKendaraan = "Motor";
        this.tarif = 2000;
    }
     @Override
    public int hitungBiaya(int jam) {
        return tarif * jam;
    }
}
