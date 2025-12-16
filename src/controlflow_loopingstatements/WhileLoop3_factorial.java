package controlflow_loopingstatements;

import java.util.Scanner;

public class WhileLoop3_factorial {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = sc.nextInt();
		int fac = 1;
		
		while(num>0) {
			fac *=num; 
			num--;
		}
		System.out.println("Factorial = " + fac);
		sc.close();

	}
	//num = 4
//	Step	num	    fact calculation	 fact result 	  num after decrement
//	1	    4	     fact = 1 × 4	          4	               3
//	2	    3	     fact = 4 × 3	          12               2
//	3	    2	     fact = 12 × 2	          24	           1
//	4	    1	     fact = 24 × 1	          24	           0

}
