public class RGBColor 
{
    // Constants for color channel limits
    private static final int MIN_CHANNEL_VALUE = 0;
    private static final int MAX_CHANNEL_VALUE = 255;

    // Constants for default color
    private static final int DEFAULT_COLOR_VALUE = 0;

    // Private variables to represent color channels
    private int red;
    private int green;
    private int blue;

    // Default constructor initializes pixel to black
    public RGBColor() 
   {
        this.red = DEFAULT_COLOR_VALUE;
        this.green = DEFAULT_COLOR_VALUE;
        this.blue = DEFAULT_COLOR_VALUE;
    }

    // Valued constructor with validation
    public RGBColor(int red, int green, int blue) 
    {
        this.red = validateAndSetChannel(red);
        this.green = validateAndSetChannel(green);
        this.blue = validateAndSetChannel(blue);
    }

    // Getter and setter methods
    public int getRed() 
    {
        return red;
    }

    public void setRed(int red) 
    {
        this.red = validateAndSetChannel(red);
    }

    public int getGreen() 
    {
        return green;
    }

    public void setGreen(int green) 
    {
        this.green = validateAndSetChannel(green);
    }

    public int getBlue() 
    {
        return blue;
    }

    public void setBlue(int blue) 
    {
        this.blue = validateAndSetChannel(blue);
    }

    // Method to set color channels simultaneously
    public void setRGB(int red, int green, int blue) 
    {
        this.red = validateAndSetChannel(red);
        this.green = validateAndSetChannel(green);
        this.blue = validateAndSetChannel(blue);
    }

    // Method to swap red and green channels
    public void swapRedAndGreen() 
    {
        int temp = red;
        red = green;
        green = temp;
    }

    // Method to print color with the greatest value
    public void printMaxColor() 
    {
        int max = Math.max(Math.max(red, green), blue);
        if (red == max) 
        {
            System.out.println("Red: " + red);
        }
        if (green == max) 
       {
            System.out.println("Green: " + green);
        }
        if (blue == max) 
       {
            System.out.println("Blue: " + blue);
        }
    }

    // Override toString method
    @Override
    public String toString() 
    {
        return "R: " + red + ", G: " + green + ", B: " + blue;
    }

    // Private method to validate and set channel value
    private int validateAndSetChannel(int value) 
    {
        if (value < MIN_CHANNEL_VALUE) 
       {
            return MIN_CHANNEL_VALUE;
        } 
        else if (value > MAX_CHANNEL_VALUE) 
        {
            return MAX_CHANNEL_VALUE;
        } 
        else 
        {
            return value;
        }
    }
}
