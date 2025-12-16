package operators;

import java.util.Scanner;

public class TernaryOperator {

	public static void main(String[] args) {
		Scanner input= new Scanner(System.in);
		
		System.out.println("enter the x value");
		int x=input.nextInt();
		
		System.out.println(x>=0? "+values" :"-values");
		
		
		input.close();
		
	

	}

}
