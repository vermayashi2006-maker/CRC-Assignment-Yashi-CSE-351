import java.util.Scanner;
public class Question65{
static boolean isPrime(int n) {
        if (n <= 1)
            return false;
      for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }
    static boolean arm(int n) {
        int temp = n;
        int sum = 0;
        int count = 0;
        int t = n;
        while (t > 0) {
            count++;
            t = t / 10;
        }
        while (n > 0) {
            int d = n % 10;
            sum = sum + (int)Math.pow(d, count);
            n = n / 10;
        }
       return sum == temp;
    }
    static boolean isPerfect(int n) {
        int sum = 0;

        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0)
                sum += i;
        }

        return sum == n;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (isPrime(num))
            System.out.println("Prime Number");
        else
            System.out.println("Not Prime");

        if (arm(num)) 
            System.out.println("Armstrong Number");
        else
            System.out.println("Not Armstrong");

        if (isPerfect(num))
            System.out.println("Perfect Number");
        else
            System.out.println("Not Perfect");
    }
}