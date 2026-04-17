import java.util.Scanner;
public class Question41{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.print("Enter size:");
int n=sc.nextInt();
int[] arr=new int[n];
System.out.print("Enter elements:");
for(int i=0;i<n;i++){
arr[i]=sc.nextInt();
}

for(int i=0;i<n;i++){
for(int j=i+1;j<n;j++){
if(arr[i]==arr[j]){
for(int k=j;k<n-1;k++){
arr[k]=arr[k+1];
}
n--;
j--;
}
}
}

for(int i=0;i<n;i++){
System.out.print(arr[i]+" ");
}
sc.close();
}
}