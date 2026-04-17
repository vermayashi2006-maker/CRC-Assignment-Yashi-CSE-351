import java.util.Scanner;
public class Question53 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m, n;
        System.out.print("Enter rows and columns: ");
        m = sc.nextInt();
        n = sc.nextInt();
        int[][] A = new int[m][n];
        int[][] B = new int[m][n];
        System.out.println("Enter elements of first matrix:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                A[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter elements of second matrix:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                B[i][j] = sc.nextInt();
            }
        }
        boolean result = true;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (A[i][j] != B[i][j]) {
                    result = false;
                    break;
                }
            }
        }
        if (result) {
            System.out.println("Matrices are equal");
        } else {
            System.out.println("Matrices are not equal");
        }
        sc.close();
    }
}