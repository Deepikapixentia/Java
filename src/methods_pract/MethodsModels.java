package methods_pract;

import java.util.Scanner;

public class MethodsModels {
	
	// if u add static in the method name then this methods will be a static methods
	
	// model 1 -- without return type and arguments

	public void model1() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Please enter some value for the user id :");
		int id=sc.nextInt();
		System.out.println("user ID is "+ id);
	
	
	}
	
	// model 2--  with return type and no arguments
	
	public String model2() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Please enter some value for the user name :");
		String name =sc.next();
	//	String res=name;
//	System.out.println("User name is "+ res); -no need to again create a obj res and store the name value
	    System.out.println("User name is "+ name); 
	    sc.close();
		// if we don't give return error - This method must return a result of type String
		return name;	
	
	}
	
	// model 3 -- no return type and having arguments
	public void model3(long phn) {
		System.out.println("User phone number is: " + phn);
	}
	
	// model 4 -- having return type and arguments
	
	public double model4(double sal) {
		System.out.println("User salary is: " + sal);
		return sal;
	}
	
	
	public static void main(String[] args) {
		MethodsModels m1= new MethodsModels();
		m1.model1();
		m1.model2();
		m1.model3(9874563210l);	
		m1.model4(98574.258);
		
	
	}	
	
}
