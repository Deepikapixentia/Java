package stringsprat;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		
		System.out.println("Enter the String to be reversed ");
		Scanner input = new Scanner(System.in);
		String str=input.next();
		reverseString(str);
		input.close();

	}

	private static void reverseString(String str) {
		
		String rev="";
		
		System.out.println(str);
		for(int i=str.length()-1;i>=0; i--) {
			
			rev=rev+str.charAt(i);			
		}	
		System.out.println("The reversed string is "+rev);
	
	}

}
