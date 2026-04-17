import java.util.Scanner;
class Question23{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.err.println("enter number:");
int n=sc.nextInt();
int temp=n,rev=0;
while(n>0){
int d=n%10;
rev=rev*10+d;
n=n/10;
}
if(temp==rev)System.out.println("Palindrome");
else System.out.println("Not Palindrome");
sc.close();
}
}