import java.util.Scanner;

public class Day93 {
    static void tampilkanGaris() {
    System.out.println("===================="); 
    } 
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        String a = in.nextLine();
        int b = in.nextInt();
        tampilkanGaris();
        System.out.println("Nama : " + a); 
        tampilkanGaris();
        System.out.println("Nilai : "+ b);
        tampilkanGaris();
        
        
    }
}
