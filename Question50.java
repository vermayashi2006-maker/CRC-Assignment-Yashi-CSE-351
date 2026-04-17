import java.util.Scanner;
public class Question50 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m,n;
        System.out.print("Enter number of rows: ");
         m= sc.nextInt();
        System.out.print("Enter number of columns: ");
        n = sc.nextInt();
        int[][] A = new int[m][n];
        int[][] transpose = new int[n][m];
        System.out.println("Enter elements of matrix:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j <n; j++) {
                A[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i <m; i++) {
            for (int j = 0; j <n; j++) {
                transpose[j][i] = A[i][j];
            }
        }
        System.out.println("Transpose:");
        for (int i = 0; i <m; i++) {
            for (int j = 0; j <n; j++) {
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}