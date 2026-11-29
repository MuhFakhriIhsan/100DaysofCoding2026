import java.util.Scanner;

public class Day89 {

    static int tambah(int a, int b) {
        return a + b;
    }
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int a = in.nextInt();

        int b = in.nextInt();

        int hasil = tambah(a, b);

        System.out.println("Hasil: " + hasil);
    }
}
