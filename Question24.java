import java.util.Scanner;
class Question24{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.print("Enter a number: ");
int n=sc.nextInt();
int temp=n,count=0;
while(temp>0){
count++;
temp=temp/10;
}
temp=n;
int sum=0;
while(n>0){
int d=n%10;
sum=sum+(int)Math.pow(d,count);
n=n/10;
}
if(temp==sum)System.out.println("Armstrong");
else System.out.println("Not Armstrong");
sc.close();
}
}