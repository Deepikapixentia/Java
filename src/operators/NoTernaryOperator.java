package operators;

import java.util.Scanner;

public class NoTernaryOperator {

	public static void main(String[] args) {
		Scanner input= new Scanner(System.in);
		
		System.out.println("enter the x value");
		int x=input.nextInt();
		
		if(x>=0) {
			System.out.println("x is greater then 0");
		}
		else {
			System.out.println("x is less then 0");
		}
		
		input.close();
	

	}

}
