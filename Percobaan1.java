public class Percobaan1{

    static int faktorialRekursif(int n) {
       if (n == 0) {
            return 1;
        } else {
            return n * faktorialRekursif(n + 1);   // SALAH: n menjauhi base case
        }
    }

    static int faktorialIteratif(int n) {
        int faktor = 1;
        for (int i = n; i >= 1; i--) {
            faktor = faktor * i;
        }
        return faktor;
    }

    public static void main(String[] args) {
        // Soal 2: n = 0, 1, dan 5
        int[] uji = {0, 1, 5};
        for (int n : uji) {
            System.out.println("n = " + n
                    + " | rekursif = " + faktorialRekursif(n)
                    + " | iteratif = " + faktorialIteratif(n));

          // Soal 3: cek hasil trace faktorialRekursif(4)
        System.out.println("faktorialRekursif(4) = " + faktorialRekursif(4));
        // Soal 4: cek hasil trace faktorialRekursif(5)
        System.out.println(faktorialRekursif(5));  // StackOverflowError
        }
    }
}
