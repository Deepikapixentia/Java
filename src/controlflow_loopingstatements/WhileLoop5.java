package controlflow_loopingstatements;

import java.util.Scanner;

public class WhileLoop5 {

	public static void main(String[] args) {
	// game
		
		Scanner sc = new Scanner(System.in);
		while(true) {	
			System.out.print("Enter a character: ");
			
		
		char c=sc.next().charAt(0);
// as we don't have the char in next input stream so we are using the string and getting the first char of that string
       if(c!='x' && c!='X') {
    	   System.out.println("you have entered "+c+" character");
       }
       else {
    	   System.out.println("game Over........");
    	   break;
       }
      
     }
		sc.close();
   }
}
