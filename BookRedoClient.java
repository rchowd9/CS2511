package bookredo;

public class BookRedoClient 
{

	public static void main(String[] args) 
	{
		// Create an object using the default constructor
        BookRedo sam = new BookRedo();
        System.out.println(sam); // Print out the object to ensure it is set to the correct default values

        // Create an object using the valued constructor
        BookRedo xavier = new BookRedo("The Three Amigos", 25, 50);
        System.out.println(xavier); // Print out the object to ensure it is set to the values passed in

        // Create an object using a valued constructor with nonsense values for numberOfPages
        BookRedo johnny = new BookRedo("Seven Deadly Sins", 2, -5);
        System.out.println(johnny); // Print out the object to ensure it is set to the default values

        // Use setters to update bookName and numberOfPages
        johnny.setBookName("Mushoku Tensei");
        johnny.setNumberOfPages(50);
        System.out.println(johnny); // Print out the object to ensure the updates are reflected

        // Set numberOfPages to a negative value using setter
        johnny.setNumberOfPages(-6);
        System.out.println(johnny); // Print out the object to ensure it retains the previous valid value

        // Print out the getters to ensure the values are set correctly
        System.out.println(johnny.getBookName()); // Print the bookName
        System.out.println(johnny.getNumberOfPages()); // Print the numberOfPages
        System.out.println(johnny.getCurrentPageReaderIsOn()); // Print the currentPageReaderIsOn

        // Test the flipPageForward method
        johnny.flipPageForward(); // Flip the page forward
        System.out.println(johnny); // Print out the object to ensure the page is flipped correctly

        // Test the percentOfBookCompleted method
        System.out.println(johnny.percentOfBookCompleted()); // Print the percentage of the book completed
    }
}
