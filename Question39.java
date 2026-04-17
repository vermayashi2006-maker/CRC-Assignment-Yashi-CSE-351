import java.util.Scanner;
public class Question39 {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n + 1]; // extra space for new element

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Input element and position
        System.out.print("Enter element to insert: ");
        int element = sc.nextInt();

        System.out.print("Enter position (1 to " + (n + 1) + "): ");
        int pos = sc.nextInt();
        if (pos < 1 || pos > n + 1) {
    System.out.println("Invalid position!");
}

        // Shift elements to the right
       for (int i = n; i >= pos; i--) {
       arr[i] = arr[i - 1];
}

       arr[pos - 1] = element;// because user input is normal and array takes input from 0

        // Display updated array
        System.out.println("Array after insertion:");
        for (int i = 0; i <= n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
