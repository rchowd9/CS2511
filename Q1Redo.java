package q1redo;
import java.util.Scanner;

public class Q1Redo 
{

	public static void main(String[] args) 
	{
		Scanner kb = new Scanner(System.in); // Creates a scanner object for user input
		
		System.out.print("Please enter a number>"); // Prompts the user to enter a number
		int num = kb.nextInt(); // Reads user input and stores it in the variable num
		
		for(int i = num; i >= 1; i--) // Outer loop for number of rows, starting from num and decreasing by 1 in each iteration
		{
			for (int j = 1; j <= i; j++) // Inner loop for printing asterisks, where the number of asterisks in each row decreases from i to 1
			{
				System.out.print("*"); // Prints an asterisk character
			}
			System.out.println(); // Proceeds to the next line after printing all asterisks in the current row
		}
	}

}
