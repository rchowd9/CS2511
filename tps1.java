package tps1;
import java.util.Scanner;

public class tps1Client 
{

    public static void main(String[] args) 
    {
        int age;
        Scanner kb = new Scanner (System.in);
        
        System.out.println("What is your age>");
        age = kb.nextInt();
        
        if (age >= 21)
        {
            System.out.println("You can drink");
        }
        
        if (age >= 18 || age < 21)
        {
            System.out.println("You can vote");
        }
        
        if (age < 18)
        {
            System.out.println("You can't vote or drink");
        }
        
        

    }

}
