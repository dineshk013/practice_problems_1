import java.util.Scanner;
public class personalDetails {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your age: ");
        String age = scanner.nextLine();

        System.out.print("Enter your address: ");
        String address = scanner.nextLine();

        System.out.println("       My Details       ");
        System.out.println("___________________________");
        System.out.println("       Name:"+name);
        System.out.println("       Age:"+age);
        System.out.println("       Address:"+address);
    }
}
