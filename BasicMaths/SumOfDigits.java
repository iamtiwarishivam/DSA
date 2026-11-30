import java.util.Scanner;
// Program to Find Sum of a Number and Sum of Odd/Even Digits of a Number.
public class SumOfDigits {
    public static void main(String[] args) {
        System.out.print("Enter a Number to Calculate Sum of Digits , Sum of Odd Digits and Sum of Even Digits : ");
        // to take number input from user
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();
        int sum = 0;
        int odd = 0;
        int even = 0;

        while(n>0){
            // to find the digit
            int digit = n%10;
            // Sum of even digits
            if (digit%2!=0){
                odd+=digit;
            } else {
                // Sum of odd digits
                even += digit;
            }
            // Sum of digits
            sum+=digit;
            // to Eliminate last digit
            n=n/10;
        }
        System.out.println("Sum of digits is " + sum + "\nSum of odd digits is " + odd + "\nSum of Even digits is " + even);
    }
}
