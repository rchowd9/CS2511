package tps2;
import java.util.Scanner;

public class tpsclient 
{

    public static void main(String[] args) 
    {
        Scanner kb = new Scanner (System.in);
        double testGrade;
        int count = 0;
        double total = 0;
        
        System.out.print("Please enter a grade from 0 to 100 or a nonpositive number to end>");
        testGrade = kb.nextDouble();
        
        while (testGrade > 0)
        {
            count++;
            total += testGrade;
            
            System.out.print("Please enter a grade from 0 to 100 or a nonpositive number to end>");
            testGrade = kb.nextDouble();
        }
        if (count != 0)
        {
            System.out.println("The average test grade is: " + (total/count));
        }
        else
        {
            System.out.println("The average could not be calculated");
        }
    }

}
