import java.util.Scanner;
public class Question47{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.print("Enter size:");
int n=sc.nextInt();
int[] a=new int[n];
System.out.print("Enter elements:");
for(int i=0;i<n;i++){
a[i]=sc.nextInt();
}
//selection sort logic
for(int i=0;i<n-1;i++){
int min=i;
for(int j=i+1;j<n;j++){
if(a[j]<a[min]){
min=j;
} }
int t=a[i];
a[i]=a[min];
a[min]=t;
}
System.out.print("Sorted array:");
for(int i=0;i<n;i++){
System.out.print(a[i]+" ");
} 
   sc.close();
    }  }
