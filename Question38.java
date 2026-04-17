import java.util.*;
class Question38{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.print("Enter size of array: ");
int n=sc.nextInt();
int arr[]=new int[n];
System.out.print("Enter elements: ");
for(int i=0;i<n;i++){
arr[i]=sc.nextInt();
}
    int s=0;
    int e=n-1;
    while(s<e){
        int temp=arr[s];
        arr[s]=arr[e];
        arr[e]=temp;
       s++;
       e--;

    }
System.out.println("Reversed array:"+Arrays.toString(arr));
sc.close();
}
}