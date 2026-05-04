
public class BookMain {

	public static void main(String[] args) {
		Book bookObj = new Book();
		System.out.println(bookObj.getTitle());
		System.out.println(bookObj.getAuthor());
		System.out.println(bookObj.getPrice());
	
		Book bookObj2=new Book("The old Man see", "Ernest Hemingway", 1050.23f);
			System.out.println(bookObj2.getTitle());
		
			
	
	}
}
