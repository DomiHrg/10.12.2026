import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //   Napišite Java program koji na ekranu ispisuje pravokutnik sastavljen od zvjezdica (*) dimenzija 4 retka i 7 stupaca.
        /*
         *******
         *****
         *****
         *****
         * */
        Scanner sc = new Scanner(System.in);
        int stupci = 7;
        int redovi = 4;

        //vanjska petlja koja ispisuje retke
        for (int i = 1; i <= redovi; i++) {

            {
                //unutarnja petlja koja ispisuje zvijezdice u retku
                for (int j = 1; j <= stupci; j++) {
                    System.out.print("*");
                }
                System.out.println();

                for (int j = 1; j <= stupci; j++) {
                    System.out.print("#");
                }
                System.out.println();

            }
        }
    }
}