public class Square 
{
    private double side;

    // Default constructor
    public Square() 
    {
        this.side = 1; // Initialize side to 1
    }

    // Valued constructor
    public Square(double side) 
    {
        if (side <= 0) 
        {
            this.side = 1; // Ensure side is positive
        } 
        else 
        {
            this.side = side;
        }
    }

    // Getter for side
    public double getSide() 
    {
        return side;
    }

    // Setter for side
    public void setSide(double side) 
    {
        if (side > 0) 
        {
            this.side = side;
        }
    }

    // Method to calculate perimeter
    public double calculatePerimeter() 
    {
        return 4 * side;
    }

    // Method to calculate area
    public double calculateArea() 
    {
        return side * side;
    }

    // toString method
    @Override
    public String toString() 
    {
        double perimeter = calculatePerimeter();
        double area = calculateArea();
        return "Square with side " + side + ", perimeter " + perimeter + ", and area " + area;
    }

    // Static method to print equations for perimeter and area
    public static void printEquations() 
    {
        System.out.println("Perimeter of square = 4 * side");
        System.out.println("Area of square = side * side");
    }

    public static void main(String[] args) 
   {
        // Testing Square class methods
        Square square1 = new Square();
        System.out.println("Square 1: " + square1);

        Square square2 = new Square(3);
        System.out.println("Square 2: " + square2);

        System.out.println("Perimeter of Square 2: " + square2.calculatePerimeter());
        System.out.println("Area of Square 2: " + square2.calculateArea());

        square2.setSide(5); // Test setter with positive value
        System.out.println("Square 2 (after setting side to 5): " + square2);

        square2.setSide(-2); // Test setter with negative value
        System.out.println("Square 2 (after setting side to -2): " + square2);

        // Test static method
        Square.printEquations();
    }
}
