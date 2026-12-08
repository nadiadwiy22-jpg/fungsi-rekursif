public class Percobaan1{

       static int faktorialRekursif(int n) {
        if (n <= 0) {                               // base case (n <= 0 agar aman dari input negatif)
            return 1;
        } else {
            return n * faktorialRekursif(n - 1);    // BENAR: n mengecil menuju 0
        }
    }
    public static void main(String[] args) {
        // Soal 4: cek hasil trace faktorialRekursif(5)
        System.out.println(faktorialRekursif(5));   // 120
    }
}
