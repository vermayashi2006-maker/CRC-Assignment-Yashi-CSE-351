import java.util.Scanner;
class Question70 {
    void reverse(String str) {
        if (str.length() == 0)
            return;
        System.out.print(str.charAt(str.length() - 1));
        reverse(str.substring(0, str.length() - 1));
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
System.out.println("enter string:");
        String s = sc.nextLine().trim();
        Question70 obj = new Question70();
        obj.reverse(s);
    }
}