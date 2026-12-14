import java.util.Scanner;

public class Zadaca_Godine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] godine = new int[7];

        for (int h = 0; h < 7; h++) {
            System.out.print("Unesi godinu " + (h + 1) + ": ");
            godine[h] = sc.nextInt();
        }

        for (int h = 0; h < 7; h++) {
            int godina = godine[h];
            if (godina % 400 == 0) {
                System.out.println(godina + " je prijestupna godina");
            } else if (godina % 100 == 0) {
                System.out.println(godina + " nije prijestupna godina");
            } else if (godina % 4 == 0) {
                System.out.println(godina + " je prijestupna godina");
            } else {
                System.out.println(godina + " nije prijestupna godina");
            }
        }
    }
}
