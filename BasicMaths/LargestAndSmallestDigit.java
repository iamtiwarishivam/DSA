import java.util.Scanner;

public class LargestAndSmallestDigit {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to find largest and smallest digit: ");
        int num = sc.nextInt();
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;

        while (num > 0) {
            int digit = num % 10;
            if (digit > largest) {
                largest = digit;
            }
            if (digit < smallest) {
                smallest = digit;
            }
            num = num / 10;
        }
        System.out.println("The largest digit is " + largest + " and the smallest digit is " + smallest);
    }
}