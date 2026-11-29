import java.util.Scanner;

public class Day89 {

    //Day89 Method Non-Void
    static int hitungUmur() {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan tahun lahir: ");
        int tahun = in.nextInt();

        int umur = 2026 - tahun;
        return umur;
    }

    public static void main(String[] args) {
        int hasil = hitungUmur();
        System.out.println("Umur saya: " + hasil + " tahun");
    }
}
