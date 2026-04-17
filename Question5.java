import java.util.*;
public class Question5{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter temperature in celsius:");
        float c=sc.nextFloat();
        double f=(c*(9.0/5.0)+32);
        System.out.println("temperature in fahrenheit will be:"+f);

        System.out.println("Enter temperature in fahrenheit:");
        float d= sc.nextFloat();
        double e=(d-32)*(5.0/9.0);
        System.out.println("temperature in celsius will be:"+e);
        sc.close();
    }
}
