import java.util.Scanner;
public class calculator {

    static int addtion(int num1, int num2){
        return num1 + num2;
    }

    static int subraction(int num1, int num2){
        return num1 - num2;
    }

    static int multiplication(int num1, int num2){
        return num1 * num2;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first number:");
        int num1 = sc.nextInt();

        System.out.println("Enter the second number:");
        int num2 = sc.nextInt();

        System.out.println("Choose the operation:");
        System.out.println("1. Addition  2. Subtraction  3. Multiplication");
        int operator = sc.nextInt();

        switch (operator){
            case 1:
                System.out.println("Addition: "+addtion(num1,num2));
                break;
            case 2:
                System.out.println("Subtraction: "+subraction(num1,num2));
                break;
            case 3:
                System.out.println("Multiplication: "+multiplication(num1,num2));
                break;
            default:
                System.out.println("Invalid input");

        }
    }
}
