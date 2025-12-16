package encapsulation;

public class EncapPract {
	
	private void radius(int rad) {
	//	as int rad is a local variable we cant use it in next class
		System.out.println("private method radius is "+ rad);
	}
	
	public void circleArea() {
		// again clearing the new local variable with rad 
		int rad=20;
		radius(rad); // calling the private method and assigning that rad and this rad
	double carea=2* Math.PI*rad; //rad cannot be resolved to a variable
		
		System.out.println("public method "+ carea);
		
	}

	public static void main(String[] args) {
		
		EncapPract ob=new EncapPract();
		ob.circleArea();
		
		
	}
}
