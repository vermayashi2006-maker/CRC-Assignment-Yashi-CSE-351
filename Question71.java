import java.util.Scanner;
class Question71 {
    int power(int base, int exp) {
        if (exp == 0)
            return 1;
        else
            return base * power(base, exp - 1);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter base:");
        int base = sc.nextInt();
        System.out.println("enter power:");
        int exp = sc.nextInt();
        Question71 obj = new Question71();
        int result = obj.power(base, exp);
        System.out.println("Result = " + result);
    }
}