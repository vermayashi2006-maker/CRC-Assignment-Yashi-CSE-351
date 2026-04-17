import java.util.Scanner;

class Question81 {

    void toggleBit(int num, int n) {

        int mask = 1 << n;

        int result = num ^ mask;

        System.out.println("Result after toggling = " + result);
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in); 

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        System.out.print("Enter bit position: ");
        int n = sc.nextInt();

        Question81 obj = new Question81();
        obj.toggleBit(num, n);
    }
}