import java.util.Scanner;
public class grades {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your score: ");
        int score = scanner.nextInt();
        
        if(score < 35 && score >= 0){
            System.out.println("Grade: F");
        } else if (score < 50 && score >= 35){
            System.out.println("Grade: C");
        } else if (score < 75 && score >= 50) {
            System.out.println("Grade: B");
        } else if (score > 75) {
            System.out.println("Grade: A");
        } else if (score < 0) {
            System.out.println("The score is invalid.");
        }
    }    
}
