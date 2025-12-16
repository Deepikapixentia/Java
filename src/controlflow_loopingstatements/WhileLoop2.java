package controlflow_loopingstatements;

import java.util.Scanner;

public class WhileLoop2 {
//sum of digits
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number for sum: ");
		int num = sc.nextInt();
		int sum = 0;
		

		while (num != 0) {
			sum += num % 10;
			num /= 10;
		}
		System.out.println("Sum of digits = " + sum);
		
		
	//Count digits in a number	
		System.out.print("Enter a number for count: ");
		int numc = sc.nextInt();
		int count=0;
		  while (numc != 0) {
	            numc /= 10;
	            count++;
	        }
	        System.out.println("Number of digits: " + count);
	        sc.close();
	}
}
