public class Percobaan3 {

    // persen = persentase laba per tahun (contoh: 5 untuk 5%)
    static double hitungLaba(double saldo, double persen, int tahun) {
        if (tahun == 0) {
            return saldo;
        } else {
            return (1 + persen / 100) * hitungLaba(saldo, persen, tahun - 1);
        }
    }

    public static void main(String[] args) {
        double saldoAwal = 100000;
        int tahun = 3;

        double hasil5 = hitungLaba(saldoAwal, 5, tahun);
        double hasil10 = hitungLaba(saldoAwal, 10, tahun);

        System.out.printf("Laba 5%%  selama %d tahun: Rp%,.2f%n", tahun, hasil5);
        System.out.printf("Laba 10%% selama %d tahun: Rp%,.2f%n", tahun, hasil10);
        System.out.printf("Selisih: Rp%,.2f%n", hasil10 - hasil5);
    }
}