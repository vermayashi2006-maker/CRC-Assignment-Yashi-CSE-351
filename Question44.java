import java.util.*;
public class Question44 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size:");
        int n=sc.nextInt();
int[] arr=new int[n];
System.out.println("enter elements:");
for(int i=0;i<n;i++){
arr[i]=sc.nextInt();
}
System.out.println("enter element to search:");
int search=sc.nextInt();
int found=0;

for(int i=0;i<n;i++){
if(arr[i]==search){
System.out.print("Found at index: "+i);
found=1;
break;
}
}

if(found==0){
System.out.print("Not Found");
}
   sc.close();
 }

    
}
