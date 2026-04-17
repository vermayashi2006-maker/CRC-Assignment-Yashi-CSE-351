import java.util.Scanner;

class Question80 {

    void checkBit(int num, int n) {

        int mask = 1 << n;

        if ((num & mask) != 0)
            System.out.println("Bit is SET");
        else
            System.out.println("Bit is NOT SET");
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);  
        System.out.print("Enter number: ");
        int num = sc.nextInt();

        System.out.print("Enter bit position: ");
        int n = sc.nextInt();

        Question80 obj = new Question80();
        obj.checkBit(num, n);
    }
}