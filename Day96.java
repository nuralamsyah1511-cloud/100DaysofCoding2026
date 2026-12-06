import java.util.Scanner;

public class Day96 {

    // Day96 Menghitung Luas Persegi dengan Method Non-Void berdasarkan parameternya
    static double luasPersegi(double s) {
        double hasil = s * s;
        return hasil;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan sisi: ");
        double s = in.nextDouble();

        double l = luasPersegi(s);
        System.out.printf("Luas persegi: %.2f", l);

        in.close();
    }
}
