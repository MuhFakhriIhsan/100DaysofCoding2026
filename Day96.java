import java.util.Scanner;

public class Day96 {
    
    static int luas(int sisi) {
        return sisi * sisi;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan sisi: ");
        int a = in.nextInt();
        
        int luasSisi = luas(a);

        System.out.println("Luas persegi: " + luasSisi);
    }
}
