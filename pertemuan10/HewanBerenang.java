package pertemuan10;
public class HewanBerenang extends Hewan {

    private String jenisSirip;

    public HewanBerenang(String nama, String habitat,
            int umur, String jenisSirip) {

        super(nama, habitat, umur);
        this.jenisSirip = jenisSirip;
    }

    @Override
    public void bergerak() {
        super.catatLogGerak("Berenang");

        System.out.println("-> " + nama +
                " berenang di " + getHabitat() +
                " menggunakan " + jenisSirip + ".");
    }
}