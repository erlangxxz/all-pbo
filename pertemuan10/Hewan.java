package pertemuan10;

public class Hewan {
    public String nama;

    private String habitat;
    private int umur;

    public Hewan(String nama, String habitat, int umur) {
        this.nama = nama;
        this.habitat = habitat;
        this.umur = umur;
    }

    public int getUmur() {
        return umur;
    }

    protected String getHabitat() {
        return habitat;
    }

    protected void catatLogGerak(String jenisGerakan) {
        System.out.println("[LOG INTERNAL] " + nama +
                " melakukan aktivitas: " + jenisGerakan +
                " di " + habitat);
    }

    public void bergerak() {
        catatLogGerak("bergerak umum");
    }

    public void info() {
        System.out.println("Nama: " + nama +
                " | Habitat: " + habitat +
                " | Umur: " + umur + " tahun");
    }
}