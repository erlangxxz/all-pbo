package QuisPertemuan12.Quis2;

public class kendaraan{

    public String jenisKendaraan;
    public int tarif;

    public int hitungBiaya(int jam) {
        return tarif * jam;
    }
}