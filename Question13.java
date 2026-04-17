import java.util.Scanner;
class Question13{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
 System.out.print("Enter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
  if(a > b){
        if(a > c)
                System.out.println("Highest number is: " + a);
            else
                System.out.println("Highest number is: " + c);
        }
        else{
        if(b > c)
                System.out.println("Highest number is: " + b);
            else
                System.out.println("Highest number is: " + c);
            sc.close();
        }
    }
}