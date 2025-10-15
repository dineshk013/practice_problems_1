import java.util.Scanner;
public class positiveNegative {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your value: ");
        int value = scanner.nextInt();

        if(value < 0){
            System.out.println("It is a negative value");
        } else if (value > 0){
            System.out.println("It is a positive value");
        } else if (value == 0) {
            System.out.println("The value is zero");
        }
    }
}
