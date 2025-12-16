package abstraction;

/*Write a Java program to create an abstract class Animal with abstract methods eat() and sleep(). 
Create subclasses Lion, and Tiger, that extend the Animal class 
and implement the eat() and sleep() methods differently based on their specific behavior.
*/
public abstract class Animal {
	//The abstract method eat in type Animal can only be defined by an abstract class
	abstract void Eat();
		
	abstract void Sleep();
	
	abstract void Name(String s); //- we can 
	
	public  abstract int Age(); //- we can
	
	//public static abstract int Age(); //- we cannot
//	The abstract method Age in type Animal can only set a visibility modifier, one of public or protected

// normal method
	
	public void NormalMethod() {
		System.out.println("In abstract we can use normal method also");
	}
}
