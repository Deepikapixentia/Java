package abstraction;

public class Tiger extends Animal{

	@Override
	void Eat() {
		 System.out.println("Tiger eats meat and occasionally hunts in water.");
	}

	@Override
	void Sleep() {
		System.out.println("Tiger sleeps in a hidden spot.");
		
	}

	@Override
	void Name(String s) {
		System.out.println("Tiger name is "+s);
		
	}

	@Override
	public int Age() {
		System.out.println("Tiger age is 10");
		return 0;
	}
	protected void test() {
		System.out.println("Test method from Tiger");
	}

}
