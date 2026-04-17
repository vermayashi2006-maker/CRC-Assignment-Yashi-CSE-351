import java.util.Scanner;

class Question82 {

    void countBits(int num) {

        int count = 0;

        while (num > 0) {
            if ((num & 1) == 1)
                count++;

            num = num >> 1;
        }

        System.out.println("Number of set bits = " + count);
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);  
        System.out.print("Enter number: ");
        int num = sc.nextInt();

        Question82 obj = new Question82();
        obj.countBits(num);
    }
}