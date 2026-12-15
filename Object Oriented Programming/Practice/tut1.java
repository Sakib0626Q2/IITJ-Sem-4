import java.util.Scanner;
public class tut1 {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        System.out.println("This is my first Java program.");

        int num;
        num = 10;
        System.out.println("The value of num is: " + num);
        
        String name = "John";
        System.out.println("My name is: " + name);

        Scanner input = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = input.nextInt();
        System.out.println("You are " + age + " years old.");
    }
}