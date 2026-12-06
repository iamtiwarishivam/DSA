import java.util.Scanner;

public class GCD {

    public static void main(String args[]) {
        System.out.println("Enter Two Numbers to find GCD");
        Scanner s = new Scanner(System.in);
        int a = s.nextInt();
        int b = s.nextInt();
        int c = a;
        int d = b;
        while(a>b || b>a) {
            if (a>b) {
                a-=b;
            } else b-=a;
        }
        System.out.println("GCD of " + c + " and " + d + " is " + a);
    }
}