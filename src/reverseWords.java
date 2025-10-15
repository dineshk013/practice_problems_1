import java.util.Scanner;

public class reverseWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String str = sc.nextLine();

        String word = "", reversed = "";
        str += " ";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch != ' ') {
                word += ch;
            } else {
                reversed = word + " " + reversed;
                word = "";
            }
        }

        System.out.println("Reversed sentence: " + reversed.trim());
    }
}
