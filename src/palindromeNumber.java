import java.util.Scanner;
public class palindromeNumber {

    static int reverseValue(int value){
        int reversedValue = 0;
        while (value > 0){
            reversedValue = reversedValue * 10 + value % 10;
            value = value/10;
        }
        return reversedValue;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value:");
        int value = sc.nextInt();
        int reversedValue = reverseValue(value);

        if(value == reversedValue){
            System.out.println("The value is palindrome");
        } else {
            System.out.println("The value is not a palindrome");
        }

    }
}
