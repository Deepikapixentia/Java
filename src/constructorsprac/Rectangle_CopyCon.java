package constructorsprac;

// Copy Constructor

/*Write a Java program to create a class called Rectangle
 *  with instance variables length and width. 
 *  Implement a parameterized constructor and a copy constructor that initializes a new object
 *  using the values of an existing object. Print the values of the variables.
*/
public class Rectangle_CopyCon {
	int length;
	int width;
	
	public Rectangle_CopyCon(int length, int width) {
		this.length=length;
		this.width=width;	
		
	}
	
// copy constructor -
//It is a constructor that takes an object of the same class as a parameter and copies its data.
	
	public Rectangle_CopyCon(Rectangle_CopyCon copyrec) {
	// assigning the instance variable to this copy class variables	
		this.length=copyrec.length;
		this.width=copyrec.width;
	}
	
	
	
	public static void main(String[] args) {
		// calling the direct rectangle constructor
		Rectangle_CopyCon rec=new Rectangle_CopyCon(45, 25);
		System.out.println("The rectangle lenght is "+rec.length);
		System.out.println("The rectangle width is "+rec.width);
		
		// calling the copy rectangle constructor by using the 1st rect obj
		
		Rectangle_CopyCon recc=new Rectangle_CopyCon(rec);
		System.out.println("The copied rectangle length is "+ recc.length);
		System.out.println("The copied rectangle width is "+ recc.width);
		
		
		
			
		
		
	}

}
