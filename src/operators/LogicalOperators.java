package operators;

import java.util.Scanner;

public class LogicalOperators {

	public static void main(String[] args) {
		
		System.out.println("enter value for x");
		Scanner input=new Scanner(System.in);
		int x=input.nextInt();
		
		System.out.println(x>0 && x<10);
		//5- true, 10- false, 0 - false
		
		System.out.println(x>0 || x<10);
		//5- true, 10- true, 11 - true, 0-true
		
		System.out.println(!(x>0 || x<10));
		// 5- false, 0- false, 11-false
		
		input.close(); //"Resource leak: 'input' is never closed" warning that why used close
		

	}

}
