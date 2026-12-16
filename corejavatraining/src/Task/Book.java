package Task;

public class Book {
	int bookId;
	String title;
	String author;
	int price;
	Book()
	{
		bookId=101;
		title="Java Programming";
		author="James Gosling";
		price=650;
	}
	void display()
	{
		System.out.println("BookId is:"+bookId);
		System.out.println("Book title:"+title);
		System.out.println("Book Author:"+author);
		System.out.println("Price is:"+price);
	
	public static void main(String[] args) {
		Book b1= new Book();
		b1.display();
	}

}
