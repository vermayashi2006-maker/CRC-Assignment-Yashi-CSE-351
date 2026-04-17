import java.util.Scanner;
class Question27{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.print("Enter a number: ");
int n=sc.nextInt();
int sum=0;
while(n>0){
int d=n%10;
sum=sum+d;
n=n/10;
}
System.out.println("Sum of digits = "+sum);
sc.close();
}
}