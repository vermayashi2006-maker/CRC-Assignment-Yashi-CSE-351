import java.util.Scanner;
public class Question51 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("Enter size: ");
        n = sc.nextInt();
        int[][] A = new int[n][n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                A[i][j] = sc.nextInt();
            }
        }
        boolean result = true;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (A[i][j] != A[j][i]) {
                    result= false;
                    break;
                }
            }
        }
        if (result) {
            System.out.println("symmetric");
        } else {
            System.out.println("not symmetric");
        }
        sc.close();
    }
}