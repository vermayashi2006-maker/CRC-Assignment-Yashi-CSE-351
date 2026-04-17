import java.util.Scanner;
public class Question62 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("Enter number of strings: ");
        n = sc.nextInt();
        sc.nextLine();
        String[] str = new String[n];
        System.out.println("Enter strings:");
        for (int i = 0; i < n; i++) {
            str[i] = sc.nextLine();
        }
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (str[i].compareTo(str[j]) > 0) {
                    String temp = str[i];
                    str[i] = str[j];
                    str[j] = temp;
                }
            }
        }
        System.out.println("Sorted strings:");
        for (int i = 0; i < n; i++) {
            System.out.println(str[i]);
        }
        sc.close();
    }
}