import java.util.Scanner;

public class Day95 {

    static int tambah(int a, int b) {
        return a + b;
    }

    static int kurang(int a, int b) {
        return a - b;
    }

    static int kali(int a, int b) {
        return a * b;
    }

    static double bagi(int a, int b) {
        return (double) a / b;
    }

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan bilangan pertama: ");
        int a = in.nextInt();

        System.out.print("Masukkan bilangan kedua: ");
        int b = in.nextInt();

        System.out.println("Penjumlahan : " + tambah(a, b));
        System.out.println("Pengurangan : " + kurang(a, b));
        System.out.println("Perkalian   : " + kali(a, b));

        if (b != 0) {
            System.out.println("Pembagian   : " + bagi(a, b));
        } else {
            System.out.println("Pembagian tidak bisa dengan nol");
        }
    }
}
