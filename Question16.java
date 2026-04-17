import java.util.Scanner;

class Question16{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
 System.out.println("Enter value of a,b,c:");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        double root1 = (-b + Math.sqrt(b*b - 4*a*c)) / (2*a);
        double root2 = (-b - Math.sqrt(b*b - 4*a*c)) / (2*a);

        System.out.println("Root1 = " + root1);
        System.out.println("Root2 = " + root2);
        sc.close();
    }
}