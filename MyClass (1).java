import java.lang.Math;
public class MyClass 
{
    public static void main(String args[]) 
    {
        System.out.println("A 3 4 right triangle has hyp" + findHypotenuse(3,4));
        System.out.println("A 15.2, 14.3 right triangle has hyp" + " " + findHypotenuse(15.2, 14.3));
    }
    
    public static double findHypotenuse(double side1, double side2)
    {
        return Math.sqrt(Math.pow(side1, 2) + Math.pow(side2, 2));
    }
}