package pertemuan10;
public class HewanDarat extends Hewan {

    private int jumlahKaki;

    public HewanDarat(String nama, String habitat,
            int umur, int jumlahKaki) {

        super(nama, habitat, umur);
        this.jumlahKaki = jumlahKaki;
    }

    @Override
    public void bergerak() {
        super.catatLogGerak("Berjalan");

        System.out.println("-> " + nama +
                " (umur " + getUmur() +
                " tahun) melangkah di " + getHabitat() +
                " dengan " + jumlahKaki + " kaki.");
    }
}