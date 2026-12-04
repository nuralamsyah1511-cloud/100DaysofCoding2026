import java.util.Scanner;

public class Day95 {

    // Method Non-Void Penjumlahan
    static int penjumlahan(int a, int b) {
        return a + b;
    }

    // Method Non-Void Pengurangan
    static int pengurangan(int a, int b) {
        return a - b;
    }

    // Method Non-Void Perkalian
    static int perkalian(int a, int b) {
        return a * b;
    }

    // Method Non-Void Pembagian
    static double pembagian(int a, int b) {
        return (double) a / b;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        int a = in.nextInt();

        System.out.print("Masukkan angka kedua: ");
        int b = in.nextInt();

        System.out.println("\nHasil Perhitungan:");
        System.out.println("Penjumlahan: " + penjumlahan(a, b));
        System.out.println("Pengurangan: " + pengurangan(a, b));
        System.out.println("Perkalian: " + perkalian(a, b));

        if (b != 0) {
            System.out.println("Pembagian: " + pembagian(a, b));
        } else {
            System.out.println("Pembagian tidak bisa dengan angka 0");
        }

        in.close();
    }
}
