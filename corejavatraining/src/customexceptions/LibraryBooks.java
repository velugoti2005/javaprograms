package customexceptions;
class BookNotAvailableException extends Exception {
	public BookNotAvailableException(String msg)
	{
		super(msg);
	}
}
class MaximumBooksLimitException extends Exception {
	public MaximumBooksLimitException(String msg)
	{
		super(msg);
	}
}
class Library {
	static int availableBooks=10;
	static int borrowedBooks=0;
	public static void Check() throws BookNotAvailableException,MaximumBooksLimitException
	{
		if(borrowedBooks>=3)
		{
			throw new MaximumBooksLimitException("Maximum 3 books Allowed");
		}
		if(availableBooks<=0)
		{
			throw new BookNotAvailableException("Books Not Available");
		}
		borrowedBooks++;
		availableBooks--;
		System.out.println("Book Borrowed successfully");
	}
}
public class LibraryBooks{
    public static void main(String [] args)
    {
        Library l = new Library();
        try{
            l.Check();
            l.Check();
            l.Check();
            l.Check();
        }
        catch(MaximumBooksLimitException | BookNotAvailableException e)
        {
            System.out.println(e.getMessage());
        }
        
    }
}