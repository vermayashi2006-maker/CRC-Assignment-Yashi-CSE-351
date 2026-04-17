
import java.util.Scanner;
public class Question43{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("enter size:");
int n=sc.nextInt();
int[] arr=new int[n];
System.out.println("enter elements:");
for(int i=0;i<n;i++){
arr[i]=sc.nextInt();
}
System.out.println("enter no. of rotations:");
int d=sc.nextInt();

d=d%n;

for(int i=0;i<d;i++){
int temp=arr[0];
for(int j=0;j<n-1;j++){
arr[j]=arr[j+1];
}
arr[n-1]=temp;
}

for(int i=0;i<n;i++){
System.out.print(arr[i]+" ");
}
sc.close();
}
}