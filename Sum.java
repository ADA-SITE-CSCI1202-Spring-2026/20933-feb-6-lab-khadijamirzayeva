import java.util.Scanner;

public class Sum {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first integer: ");
        int firstNumber = input.nextInt();

        System.out.print("Enter the second integer: ");
        int secondNumber = input.nextInt();

        input.close();

        int sum = firstNumber + secondNumber;
        System.out.println("The sum of " + firstNumber + " and " + secondNumber + " is: " + sum);
    }
}
