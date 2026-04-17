import java.util.Scanner;

class Question11
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of days: ");
        int days = sc.nextInt();

        int years = days / 365;
        days = days % 365;

        int weeks = days / 7;
        days = days % 7;

        System.out.println("Years: " + years + ", Weeks: " + weeks + ", Days: " + days);
        sc.close();
    }
}