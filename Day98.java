import java.util.Scanner;

public class Day98 {

    static int fibonacci(int n) {

        if (n == 1 || n == 2) {
            return 1;
        } else {
            return fibonacci(n - 1) + fibonacci(n - 2);
        }
    }

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan jumlah deretan: ");
        int n = in.nextInt();

        System.out.println("Deretan Fibonacci:");

        for (int i = 1; i <= n; i++) {
            System.out.print(fibonacci(i) + " ");
        }
    }
}
