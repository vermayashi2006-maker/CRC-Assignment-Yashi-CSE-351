import java.util.Scanner;
class Question72 {
    int sum(int n) {
        if (n == 0)
            return 0;
        else
            return n + sum(n - 1);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter numbers:");
        int n = sc.nextInt();
        Question72 obj = new Question72();
        int result = obj.sum(n);
        System.out.println("Sum of terms:= " + result);
    }
}