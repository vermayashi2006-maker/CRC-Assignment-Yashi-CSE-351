import java.util.Scanner;
public class Question45{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);

System.out.print("Enter size:");
int n=sc.nextInt();

int[] arr=new int[n];

System.out.print("Enter elements (sorted):");
for(int i=0;i<n;i++){
arr[i]=sc.nextInt();
}

System.out.print("Enter key:");
int key=sc.nextInt();

int beg=0,end=n-1,found=-1;

while(beg<=end){
int mid=(beg+end)/2;

if(arr[mid]==key){
found=mid;
break;
}
else if(arr[mid]<key){
beg=mid+1;
}
else{
end=mid-1;
}
}

if(found!=-1){
System.out.print("Found at index "+found);
}
else{
System.out.print("Not Found");
}
sc.close();
}
}