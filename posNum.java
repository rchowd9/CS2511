import java.util.Scanner;

public class Main 
{
    public static void main(String[] args) 
{
        Scanner scanner = new Scanner(System.in);
        int total = 0;

        while (true)
        {
            System.out.print("Enter a positive number (0 to end): ");
            int num = scanner.nextInt();

            if (num <= 0) {
                break;
            }

            for (int i = 1; i <= num; i++) {
                total += i;
            }
        }

        System.out.println("Total sum: " + total);
    }
}
