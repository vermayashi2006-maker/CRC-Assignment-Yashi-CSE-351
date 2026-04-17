import java.util.Scanner;
public class Question55 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str;
        System.out.print("Enter a string: ");
        str = sc.nextLine();
        String copy = "";
        for (int i = 0; i < str.length(); i++) {
            copy = copy + str.charAt(i);
        }
        System.out.println("Copied string: " + copy);
        sc.close();
    }
}