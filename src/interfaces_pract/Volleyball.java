package interfaces_pract;

//public class Volleyball implements Football{
//The type Football cannot be a superinterface of Volleyball; a superinterface must be an interface

	
//public class Volleyball extends Football{	
//Implicit super constructor Football() is undefined for default constructor. Must define an explicit constructor	
// to resolve this error - we have to create default constructor for football or remove the parameterized constructor
	
public class Volleyball implements Playable{	
	
	@Override
	public void Play() {
		System.out.println("Playing Volleyball");
	}

	@Override
	public String Greet() {
		System.out.println("Greet method impementation from volleyball class");
		return null;
	}
	
	public Volleyball() {
		System.out.println("constructor class of volleyball");
	}
	
	

}
