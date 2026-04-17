import java.util.Scanner;
public class Question40{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.print("Enter size:");
int n=sc.nextInt();
int[] arr=new int[n];
System.out.print("Enter elements:");
for(int i=0;i<n;i++){
arr[i]=sc.nextInt();
}
System.out.print("Enter position:");
int pos=sc.nextInt();

for(int i=pos;i<n-1;i++){
arr[i]=arr[i+1];
}

for(int i=0;i<n-1;i++){
System.out.print(arr[i]+" ");
}
sc.close();
}
}