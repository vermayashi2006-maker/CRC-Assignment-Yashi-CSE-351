import java.util.Scanner;
class Question69 {
    void TOH(int n,char s,char aux,char dest) {
        if (n == 1) {
            System.out.println("move disk 1 from " + s + " to " + dest);
            return;
        }
        TOH(n - 1, s, dest, aux);
        System.out.println("move disk " + n + " from " + s + " to " + dest);
        TOH(n - 1, aux, s, dest);
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter number of disks: ");
        int n = sc.nextInt();
        Question69 obj = new Question69();
        obj.TOH(n, 's', 'a', 'd');
    }
}