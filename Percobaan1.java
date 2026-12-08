public class Percobaan1 {

    static int faktorialRekursif(int n) {
        if (n == 0) {                       // base case
            return 1;
        } else {                            // recursion call
            return n * faktorialRekursif(n - 1);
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
        System.out.println("Faktorial rekursif 5 = " + faktorialRekursif(5));
        System.out.println("Faktorial iteratif 5 = " + faktorialIteratif(5));
    }
}