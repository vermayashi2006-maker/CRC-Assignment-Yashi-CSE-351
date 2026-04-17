import java.util.Scanner;
public class Question56 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1, str2;
        System.out.print("Enter first string: ");
        str1 = sc.nextLine();
        System.out.print("Enter second string: ");
        str2 = sc.nextLine();
        String result = "";
        for (int i = 0; i < str1.length(); i++) {
            result = result + str1.charAt(i);
        }
        for (int i = 0; i < str2.length(); i++) {
            result = result + str2.charAt(i);
        }
        System.out.println("Concatenated string: " + result);
        sc.close();
    }
}