
public class Book {
	private String title;
	private String author;
	private float price;
	
	//no argumnent constructor
//	public Book() {
//		title="Boardroom";
//		author="Achut Godbole";
//		price=1534.95f;
//	}
//	
	//Parameterized Constructor
//	public Book(String v_title, String v_author, float v_price) {
//		title = v_title;
//		author = v_author;
//		price = v_price;
//	}
//	
	//Parameterized Constructor
//		public Book(String v_author, float v_price, String v_title) {
//			title = v_title;
//			author = v_author;
//			price = v_price;
//		}
	
		
	
	public Book() {
		super();
		
		
		
	}
	
	public Book(String title, String author, float price) {
		super();
		this.title = title;
		this.author = author;
		this.price = price;
	}

	public Book(String author, float price, String title) {
		super();
		this.author = author;
		this.price = price;
		this.title = title;
	}

	public String getTitle() {
		return title;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public float getPrice() {
		return price;
	}
	public void setPrice(float price) {
		this.price = price;
	}
	
	
}
