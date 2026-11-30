import java.util.Scanner;

public class Day90 {

    //Day parameter method
    static void hitungLuas(int sisi) {
        int luas = sisi * sisi;

        System.out.println("Luas persegi: " + luas);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan panjang sisi: ");
        int s = in.nextInt();

        // Memanggil method dan mengirim nilai parameter
        hitungLuas(s);

    }
}
