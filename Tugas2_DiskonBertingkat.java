import java.util.Scanner;

public class Tugas2_DiskonBertingkat {

    // ke = tahap diskon yang sedang dihitung (mulai dari 1)
    static double hitungDiskon(double harga, int tahap, int ke) {
        if (ke > tahap) {                       // base case: semua tahap selesai
            return harga;
        } else {                                // recursion call
            double hargaBaru = harga - (0.10 * harga);   // diskon 10% dari harga sebelumnya
            System.out.printf("Harga setelah diskon tahap %d: Rp%,.2f%n", ke, hargaBaru);
            return hitungDiskon(hargaBaru, tahap, ke + 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan harga awal: ");
        double hargaAwal = sc.nextDouble();
        System.out.print("Masukkan jumlah tahapan diskon: ");
        int tahap = sc.nextInt();

        System.out.printf("Harga awal: Rp%,.2f%n", hargaAwal);
        double hargaAkhir = hitungDiskon(hargaAwal, tahap, 1);
        System.out.printf("Harga akhir: Rp%,.2f%n", hargaAkhir);
    }
}