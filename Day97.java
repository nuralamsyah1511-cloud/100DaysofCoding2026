public class Day97 {

    // Day97 Method Rekursif
    static void hitungAngka(int angka) {

        if (angka <= 5) {
            System.out.println(angka);
            hitungAngka(angka + 1);
        }
    }

    public static void main(String[] args) {
        hitungAngka(1);

    }
}
