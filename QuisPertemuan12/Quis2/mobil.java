package QuisPertemuan12.Quis2;

public class mobil extends kendaraan{
    public mobil() {
        jenisKendaraan = "mobil";
        tarif = 5000;
    }

    @Override
    public int hitungBiaya(int jam) {
        return tarif * jam;
    }
}