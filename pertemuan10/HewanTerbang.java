package pertemuan10;
public class HewanTerbang extends Hewan {

    private double bentangSayap;

    public HewanTerbang(String nama, String habitat,
            int umur, double bentangSayap) {

        super(nama, habitat, umur);
        this.bentangSayap = bentangSayap;
    }

    @Override
    public void bergerak() {
        super.catatLogGerak("Terbang");

        System.out.println("-> " + nama +
                " mengudara melintasi " + getHabitat() +
                " dengan bentang sayap " +
                bentangSayap + " meter.");
    }
}