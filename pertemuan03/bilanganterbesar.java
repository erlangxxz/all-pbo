package pertemuan03;

import java.util.Scanner;

public class bilanganterbesar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a, b;

        System.out.print("Masukkan bilangan pertama: ");
        a = input.nextInt();

        System.out.print("Masukkan bilangan kedua: ");
        b = input.nextInt();

        if (a > b) {
            System.out.println("Bilangan terbesar adalah: " + a);
        } else if (b > a) {
            System.out.println("Bilangan terbesar adalah: " + b);
        } else {
            System.out.println("Kedua bilangan sama besar");
        }

        input.close();
    }
}
