package abstraction;

public class MainClass {

	public static void main(String[] args) {
		
		Tiger t = new Tiger();
	//	Animal t=new Tiger();
		t.Eat();
		t.Sleep();
		t.Name("naina");
		t.Age();
		t.test();
		// directly access the parent class methods with same object
		t.NormalMethod();
		// cant access the other method with same object
	//	t.gr
		
	//	Animal l=new Lion();
// getting error for the greet method -
//Even though l refers to a Lion object, the compiler only looks at the Animal class for available methods, and greet() is not declared there.
		Lion l=new Lion();
		System.out.println("---------------------");
		l.Eat();
		l.Sleep();
		l.Name("gauri");
		l.Age();
		l.greet();
		l.NormalMethod();				
		//	l.test();							
	}

}
