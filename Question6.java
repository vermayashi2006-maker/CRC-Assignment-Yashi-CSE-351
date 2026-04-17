import java.util.Scanner;

public class Question6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       System.out.print("enter principal:");
        double principal = sc.nextDouble();
        System.out.print("enter rate:");
        double rate = sc.nextDouble();
        System.out.print("enter time:");
        double time = sc.nextDouble();

        double S = (principal * rate * time) / 100;
        double amount = principal * Math.pow((1 + rate / 100), time);
        double C = amount - principal;

        System.out.println("SimpleInterest: "+S);
        System.out.println("CompoundInterest: "+C);

        sc.close();
    }
}