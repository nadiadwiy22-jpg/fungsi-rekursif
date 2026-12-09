public class Percobaan3_{

    static double hitungLaba(double saldo, int tahun) {
        if (tahun == 0) {
            return saldo;
        } else {
            return 1.11 * hitungLaba(saldo, tahun - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println("hitungLaba(100000, 0) = " + hitungLaba(100000, 0));
        System.out.println("hitungLaba(100000, 1) = " + hitungLaba(100000, 1));
    }
}