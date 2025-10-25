import java.util.Scanner;

public class LatihanA {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan bilangan pertama: ");
        int a = input.nextInt();
        
        System.out.print("Masukkan bilangan kedua: ");
        int b = input.nextInt();
        
        int sum = a + b;
        System.out.println("Jumlahnya: " + sum);
        
        input.close();
    }
}
