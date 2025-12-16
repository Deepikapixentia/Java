package encapsulation.hacker;

/*Write a Java program to create a class called “Book” 
 * with private instance variables title, author, and price. 
 * Provide public getter and setter methods to access and modify these variables. 
 * Add a method called applyDiscount() that takes a percentage as a parameter and 
 * reduces the price by that percentage.
 */
public class BookExc {

	
	private String title;
	private String author;
	private int price;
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
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
		System.out.println("The actual book price is "+ price +"rs");
	}
	
	
	// discount calculation method
	public void discount(double percentage) {
		if (percentage >0 && percentage < 100) {
			this.price -=this.price *(percentage/100);
		}
		
		}
	
/*	 public void upgradeRam(int additionalRam) {
	        if (additionalRam > 0) {
	            this.ramSize += additionalRam;
	        }
*/
	
	
	public static void main(String[] args) {
		BookExc be=new BookExc();
		
		be.setTitle("Self story");
		String title =be.getTitle();
		System.out.println("The book name is "+ title);
		
		be.setAuthor("Deepika lakkamraju");
		String author =be.getAuthor();
		System.out.println("The "+ "'" +title + "'"+" book author is " +author);
		
		be.setPrice(2500);
		be.discount(25);
		double fprice=be.getPrice();
		System.out.println("The final price of the book is "+fprice+"rs");
		
	}
	
}
