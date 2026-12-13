import java.util.Scanner;

public class addtwono {
    public float addNumbers() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();

        float sum = num1 + num2;
        scanner.close();
        return sum;
    }
}