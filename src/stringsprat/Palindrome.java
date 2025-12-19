package stringsprat;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		
		System.out.println("Enter the String to be reversed ");
		Scanner input = new Scanner(System.in);
		String str=input.next();
		reverseString(str);
		input.close();

	}

	private static void reverseString(String str) {
		str=str.toLowerCase();
		String rev="";
		
		System.out.println(str);
		for(int i=str.length()-1;i>=0; i--) {
			
			rev=rev+str.charAt(i);			
		}	
		System.out.println("The reversed string is "+rev);
		
		if(rev.equals(str)) {
			System.out.println("The given String "+str+ " is a palindrome");
		}
		else{
			System.out.println("The given String "+str+ " is not a palindrome");
		}
	}
}
