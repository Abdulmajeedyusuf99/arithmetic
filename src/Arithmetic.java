import java.util.Scanner;
public class Arithmetic {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first integer: ");
        int num1 = input.nextInt();
        System.out.print("Enter second integer: ");
        int num2 = input.nextInt();
        int num1Square = num1 * num1;
        int num2Square = num2 * num2;
        int sum = num1Square + num2Square;
        int difference = num1Square - num2Square;
        System.out.printf("square of first integer is: %d%n square of second integer is: %d%n", num1Square,num2Square);
        System.out.printf("sum of their square is: %d%n",sum);
        System.out.printf("difference of their square is: %d%n", difference);

    }
}
