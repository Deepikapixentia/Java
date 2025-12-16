package controlflow_loopingstatements;

import java.util.Scanner;

public class WhileLoop4_naturalnum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number for the nth natural number: ");
		int num = sc.nextInt();
		int sum =0;
		int i=1;
		
//	sum of n natural numbers formulae n(n+1)/2 in java just adding the numbers using i++
		
		while(i<=num) {
			sum +=i;
			i++;
			}
		System.out.println("the sum of first "+ num+ " natural numbers are "+sum);
		
		sc.close();

	}

}
