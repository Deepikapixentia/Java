package methods_pract;

import encapsulation.ClockTimes;

public class MethodDemo2 {

	// instance method 
	
	public void natsum(int n) {
		int res = n*(n+1)/2;
		System.out.println("Sum of "+ n +" natural numbers is " +res);
	
	}
	
	// static methods
	
	public static void natsum2(int n1) {
		int res1 = n1*(n1+1)/2;
		System.out.println("Sum of "+ n1 +" natural numbers is " +res1);
	}
	
	
	public static void main(String[] args) {
	
		// to call the instance methods
		
		MethodDemo2 obj= new MethodDemo2();
		obj.natsum(5);
		obj.natsum(10);
		obj.natsum(100);
		obj.natsum(1000);
		
	
		
		// to call the static methods
		MethodDemo2.natsum2(200);
		MethodDemo2.natsum2(20);
		
	

	}

}
