
class Fruits {
    protected String name;
    protected String color;

    Fruits(String name, String color) {
        this.name = name;
        this.color = color;
    }

    void showInfo() {
        System.out.println("Nama buah : " + name);
        System.out.println("Warna     : " + color);
    }
}

class CitrusFruit extends Fruits {
    protected double vitaminC; // mg per 100 gram

    CitrusFruit(String name, String color, double vitaminC) {
        super(name, color);
        this.vitaminC = vitaminC;
    }

    @Override
    void showInfo() {
        super.showInfo();
        System.out.println("Golongan  : Jeruk-jerukan (citrus)");
        System.out.println("Vitamin C : " + vitaminC + " mg/100 gram");
    }
}

class Orange extends CitrusFruit {
    private String variety;

    Orange(String variety) {
        super("Jeruk", "Oranye", 53.2);
        this.variety = variety;
    }

    @Override
    void showInfo() {
        super.showInfo();
        System.out.println("Varietas  : " + variety);
        System.out.println("Rasa      : manis asam");
    }
}

public class Soal2_Fruits{
    public static void main(String[] args) {
        System.out.println("=== KUIS 2: MULTILEVEL INHERITANCE (FRUITS) ===\n");
        Orange jeruk = new Orange("Jeruk Pontianak");
        jeruk.showInfo();
    }
}
