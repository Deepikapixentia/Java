package constructorsprac;

public class ConstructorPra {
	
//	public static void ConstructorPra() { --This method has a constructor name
		
//	public static ConstructorPra() --Illegal modifier for the constructor in type ConstructorPra; only public, protected & private are permitted
		
	int x, y;
	String name;
	
	public ConstructorPra() {
		this(10, 20, "deepika");
		System.out.println("Default constructor");		
		System.out.println("x value is "+x);
		System.out.println("y value is "+y);
		System.out.println("name value is "+name);
		System.out.println();
	}
	
	public ConstructorPra(int x, int y, String name) {
		System.out.println("Parameterized constructor");
		System.out.println("x value is "+x);
		System.out.println("y value is "+y);
		System.out.println("name value is "+name);
		System.out.println();
		method(60, "lakkamraju"); 
         this.method(x, name); //we can use the above values for the x and name or give your new data
       //this.method(40, "lakkamraju");		
	}
		
	public void method(int x, String name) {
	//	this.x=x; //Cannot use this in a static context so removed the static
		this.name=name; //name value is deepika in default
	// if you give new data for x and name that values will be assigned to default variables
		System.out.println("the vlaue of x is "+x);
		System.out.println("the vlaue of name is "+name);
		System.out.println();				
	}
		
				
	public static void main(String[] args) {
		new ConstructorPra();		
	//	new ConstructorPra(10, 20, "deepika"); -- used this()
		
	}

}
