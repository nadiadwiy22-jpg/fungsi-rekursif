import java.util.Scanner;

public class Tugas16 {

    // Rekursif: 2 + 4 + 6 + ... (N bilangan genap pertama)
    static int jumlahGenapRekursif(int n) {
        if (n == 0) {                           // base case
            return 0;
        } else {                                // recursion call: bilangan genap ke-n = 2n
            return (2 * n) + jumlahGenapRekursif(n - 1);
        }
    }

    // Iteratif
    static int jumlahGenapIteratif(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            total += 2 * i;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        // cetak deret: 2 + 4 + 6 + ...
        System.out.print("Deret: ");
        for (int i = 1; i <= n; i++) {
            System.out.print(2 * i);
            if (i < n) {
                System.out.print(" + ");
            }
        }
        System.out.println();

        int rekursif = jumlahGenapRekursif(n);
        int iteratif = jumlahGenapIteratif(n);

        System.out.println("Total (rekursif) = " + rekursif);
        System.out.println("Total (iteratif) = " + iteratif);
        System.out.println(rekursif == iteratif ? "Kedua hasil SAMA" : "Kedua hasil BERBEDA");
    }
}