import java.util.Scanner;
public class Percobaan2 {

    static int hitungPangkat(int x, int y) {
        if (y == 0) {
            return 1;
        } else {           
            return x * hitungPangkat(x, y - 1);
        }
    }

    public static void main(String[] args) {
       System.out.println("hitungPangkat(5,0) = " + hitungPangkat(5, 0));
        System.out.println("hitungPangkat(0,5) = " + hitungPangkat(0, 5));
    }
}