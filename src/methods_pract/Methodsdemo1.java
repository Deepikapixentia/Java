package methods_pract;

public class Methodsdemo1 {

	public static void main(String[] args) {
		
		// to write the code for sum of n natural numbers
		
	// first 5 natural numbers 12345
	int n1=5;
	int res1 = n1*(n1+1)/2;
	System.out.println("Sum of "+ n1 +" natural numbers is " +res1);
	
	// first 10 12345678910
	int n2=10;
	int res2 = n2*(n2+1)/2;
	System.out.println("Sum of "+ n2 +" natural numbers is " +res2);
	
	int n3=100;
	int res3 = n3*(n3+1)/2;
	System.out.println("Sum of "+ n3 +" natural numbers is " +res3);
	
	
	// in this way we have to create n no.of objects and results to over come this we can create a method and 
	// call the obj no of times 
	
	// calling another class method in this class
	
	MethodDemo2 ob= new MethodDemo2();
	ob.natsum(1000);

	}

}
