package abstraction;

public class Lion extends Animal {
	
//	The type Loin must implement the inherited abstract method Animal.Eat()
	
	@Override
	void Eat() {
		System.out.println("Lion eats meat. ");
		
	}

	@Override
	void Sleep() {
		System.out.println("Lion sleeps on grassland.");
		}			

	@Override
	void Name(String s) {
		System.out.println("The lion name is "+ s);
		
	}

	@Override
	public int Age() {
		System.out.println("Lion age is 5");
		return 0;
		
	}
	public void greet() {
		System.out.println("Hi....");
	}
	
	


}
