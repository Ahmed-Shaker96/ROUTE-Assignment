import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner Input = new Scanner(System.in);
        System.out.println("Enter First number");
        int num1 = Input.nextInt();
        System.out.println("Enter Second number");
        int num2 = Input.nextInt();

        System.out.println("The Sum of Two Numbers is " + (num1 + num2));
        System.out.println("Difference of Two Numbers is " + (num1 - num2));
        System.out.println("Product of Two Numbers is " + (num1 * num2));
        System.out.println("Remainder of (num1 % num2) is " + (num1 % num2));

        if (num1 > num2) {
            System.out.println("num1 is greater");
        } else if (num2 > num1) {
            System.out.println("num2 is greater");
        } else {
            System.out.println("Both numbers are equal");
        }

        if (num1 > 0 && num2 > 0) {
            System.out.println("Both are positive");
        } else if (num1 > 0 || num2 > 0) {
            System.out.println("One is positive");
        } else {
            System.out.println("No positives");
        }

        String Greater = (num1 > num2) ? "num1 is greater" : "num2 is greater or equal";
        String EvenOrOdd = (num1 % 2 == 0) ? "num1 is even" : "num1 is odd";
        System.out.println(Greater);
        System.out.println(EvenOrOdd);
    }
}
