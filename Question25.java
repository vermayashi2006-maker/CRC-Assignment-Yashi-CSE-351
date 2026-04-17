import java.util.Scanner;
class Question25{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.print("Enter a number: ");
int n=sc.nextInt();
int temp=n,sum=0;
while(n>0){
int d=n%10;
int fact=1;
for(int i=1;i<=d;i++){
fact=fact*i;
}
sum=sum+fact;
n=n/10;
}
if(temp==sum)System.out.println("Strong");
else System.out.println("Not Strong");
sc.close();
}
}