package QuisPertemuan12.Quis2;

public class bus extends kendaraan{
  public bus() {
        jenisKendaraan = "bus";
        tarif = 10000;
    }

    @Override
    public int hitungBiaya(int jam) {
        return tarif * jam;
    }   
}
