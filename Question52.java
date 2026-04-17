import java.util.Scanner;
public class Question52 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m, n;
        System.out.print("Enter rows and columns: ");
        m = sc.nextInt();
        n = sc.nextInt();
        int[][] A = new int[m][n];
        int sum = 0;
        System.out.println("Enter elements of matrix:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                A[i][j] = sc.nextInt();
            }
        }
        if (m == n) {
            for (int i = 0; i < m; i++) {
                sum += A[i][i];
            }
            System.out.println("Sum of diagonal elements: " + sum);
        } else {
            System.out.println("Matrix is not square");
        }
        sc.close();
    }
}