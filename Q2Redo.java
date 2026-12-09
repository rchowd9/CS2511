package q2redo;
import java.util.Scanner;

public class Q2Redo 
{

	public static void main(String[] args) 
	{
		Scanner kb = new Scanner(System.in); // Creates a Scanner object to read user input

		int biggestNum = 0; // Initializes variable to store the biggest number entered
		int smallestNum = 0; // Initializes variable to store the smallest number entered
		
		System.out.print("Please enter a number"); // prompts user to enter a number
		int num = kb.nextInt(); // Reads user input and stores it in num
		
		while(num >= 0) // Loop condition based on Sentinel value (enter negative number to exit)
		{
			if (smallestNum == 0 || num < smallestNum) // Checks if number user entered is smaller than smallestNum
			{
				smallestNum = num; // update smallestNum if condition is true
			}
			
			if (biggestNum == 0 || num > biggestNum) // Checks if number user entered is greater than biggestNum
			{
				biggestNum = num; // update biggestNum if condition is true
			}
			
			System.out.print("Please enter a number>"); // prompts user for input
			num = kb.nextInt(); // Reads user input and updates loop variable
		}
		
		if (smallestNum > 0) // Checks if any positive numbers were entered
		{
			System.out.println(biggestNum + " minus " + smallestNum + " equals " + (biggestNum - smallestNum)); // Prints the difference between the largest and smallest numbers entered
		}
		else
		{
			System.out.println("No valid positive integers entered"); // Prints a message that no positive numbers were entered
		}

	}

}
