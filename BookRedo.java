package bookredo;

public class BookRedo 
{
	private String bookName; // stores bookName
    private int numberOfPages; // stores number of pages
    private int currentPageReaderIsOn; // stores current page reader is on
    
    public BookRedo(String bookName, int currentPageReaderIsOn, int numberOfPages) 
    {
        this.bookName = bookName;  // Assigns the provided bookName to the instance variable
        if (numberOfPages > 0) // Checks if the provided numberOfPages is greater than 0
        {
            this.numberOfPages = numberOfPages; // Assigns the provided numberOfPages to the instance variable
        } 
        else 
        {
            this.numberOfPages = 10; // Default value if numberOfPages is not valid
        }
        this.currentPageReaderIsOn = currentPageReaderIsOn; // Initializes the currentPageReaderIsOn to the provided value
    }

    public BookRedo() 
    {
    	bookName = "The Cat in the Hat"; 
    	numberOfPages = 44; // // Calls the valued constructor with default values
    }
    
    public String getBookName() 
    {
        return bookName; // returns the value of bookName
    }

    public void setBookName(String bookName) 
    {
        this.bookName = bookName; // sets the value of bookName
    }

    public int getNumberOfPages() 
    {
        return numberOfPages; // returns the numberOfPages read
    }

    public void setNumberOfPages(int numberOfPages) 
    {
        if (numberOfPages > 0) // Checks if the provided numberOfPages is greater than 0
        {
            this.numberOfPages = numberOfPages; // Assigns the provided numberOfPages to the instance variable
        } 
        else 
        {
            this.numberOfPages = 10; // default value if numberOfPages is not valid
        }
    }
    
    public int getCurrentPageReaderIsOn() 
    {
        return currentPageReaderIsOn; // Returns the value of currentPageReaderIsOn
    }

    public void flipPageForward() 
    {
        if (currentPageReaderIsOn < numberOfPages - 1) // Checks if current page is less than total pages
        {
            currentPageReaderIsOn++; // Increments the value of currentPageReaderIsOn
        }
    }
    
    public double percentOfBookCompleted() 
    {
        return (double) currentPageReaderIsOn / numberOfPages; // Calculates the percentage of book completed
    }
    
    public String toString() 
    {
        return bookName + ", " + currentPageReaderIsOn + "/" + numberOfPages + " pages read"; // Returns a string representation of the object
    }
}
