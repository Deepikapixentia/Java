package controlflow_decisionmakingstatements;

import java.util.Scanner;

public class IfElse {

	public static void main(String[] args) {
		
        Scanner input= new Scanner(System.in);
		
		System.out.println("enter the your age");
		int x=input.nextInt();
		if(x>=18) {
			System.out.println("You are eligible to vote.");
		}
		else {
			System.out.println("You are not eligible to vote.");
		}
		input.close();
		
	}

}
