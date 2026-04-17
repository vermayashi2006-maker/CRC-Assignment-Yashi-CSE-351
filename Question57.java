import java.util.Scanner;
public class Question57 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1, str2;
        System.out.print("Enter first string: ");
        str1 = sc.nextLine();
        System.out.print("Enter second string: ");
        str2 = sc.nextLine();
        boolean result = true;
        if (str1.length() != str2.length()) {
            result = false;
        } else {
            for (int i = 0; i < str1.length(); i++) {
                if (str1.charAt(i) != str2.charAt(i)) {
                    result = false;
                    break;
                }
            }
        }
        if (result) {
            System.out.println("Strings are equal");
        } else {
            System.out.println("Strings are not equal");
        }
        sc.close();
    }
}