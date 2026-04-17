import java.util.Scanner;
class Question67 {
    int fact(int n) {
        if (n == 0 || n == 1)
            return 1;
        else
            return n * fact(n - 1);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number:");
        int num = sc.nextInt();
        Question67 f = new Question67();   
        int ans = f.fact(num);
        System.out.println("Factorial = " + ans);
    }
}