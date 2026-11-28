import java.util.Scanner;

public class Day88 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Nama: ");
        String nama = in.nextLine();

        System.out.print("Umur: ");
        int umur = in.nextInt();

        sapa(nama, umur);
    }

    public static void sapa(String nama, int umur) {
        System.out.println("Halo " + nama + ", umur kamu " + umur + " tahun.");
    }
}
