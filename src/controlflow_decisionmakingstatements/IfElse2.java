package controlflow_decisionmakingstatements;

import java.util.Scanner;

public class IfElse2 {

	public static void main(String[] args) {
		
		
        Scanner input= new Scanner(System.in);		
		System.out.println("Enter your marks: ");
		int x=input.nextInt();
		
		if(x>=90 && x<=100) {
			System.out.println("You got Grade A+");			
		}
		else if(x>=80 && x<=89) {
			System.out.println("You got Grade A");
		}
		else if(x>=70 && x<=79) {
			System.out.println("You got Grade B");
		}
		else if(x>=60 && x<=69) {
			System.out.println("You got Grade C");
		}
		else if(x>=50 && x<=59) {
			System.out.println("You got Grade D");
		}
		else if(x>=0 && x<50){
			System.out.println("You are Failed");
		}
		else {
			System.out.println("Invalid input. Marks should be between 0 and 100.");
		}
		input.close();

	}

}
