import java.util.Scanner;

/**
 * PowerOfTwo
 */
public class PowerOfTwo {

    public static void main(String[] args) {
        System.out.print("Enter any Number :- ");
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        while (n>1) {
        n = n/2;
        System.out.print(n);
        }
    }
}