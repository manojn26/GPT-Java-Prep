import java.util.ArrayList;
import java.util.Scanner;

public class Loops {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            System.out.println("2 X " + i + " = " + (2 * i));
        }

        ArrayList<String> names = new ArrayList<>();
        names.add("Manoj");
        names.add("Kumar");

        for (String n : names) {
            System.out.println(n);
        }

        Scanner in = new Scanner(System.in);
        System.out.println("Hey, Enter a number");
        int userinputNumber = in.nextInt();
        System.out.println("I will a song " + userinputNumber + " times for u");

        int i = 0;
        while (i < userinputNumber) {
            System.out.println("JINGLE BELLS, JINGLE BELLS... JINGLE ON THE BELLS");
            i++;
        }

        in.close();
    }
}
