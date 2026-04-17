import java.util.Scanner;
public class Question59 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str;
        System.out.print("Enter a string: ");
        str = sc.nextLine();
        String rev = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);
        }
        boolean result = true;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != rev.charAt(i)) {
                result = false;
                break;
            }
        }
        if (result) {
            System.out.println("String is palindrome");
        } else {
            System.out.println("String is not palindrome");
        }
        sc.close();
    }
}