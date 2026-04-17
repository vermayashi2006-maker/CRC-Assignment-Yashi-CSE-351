import java.util.Scanner;
public class Question61 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str;
        System.out.print("Enter a string: ");
        str = sc.nextLine();
        String lower = str.toLowerCase();
        String upper = str.toUpperCase();
        System.out.println("Lowercase: " + lower);
        System.out.println("Uppercase: " + upper);
        sc.close();
    }
}