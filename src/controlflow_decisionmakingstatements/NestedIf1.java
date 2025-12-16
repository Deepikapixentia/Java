package controlflow_decisionmakingstatements;

import java.util.Scanner;

public class NestedIf1 {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("enter your username and password");
		String username=input.next();
		String password=input.next();
			
		if(username.equals("deepika") && password.equals("test123")) {
			System.out.println("user login");
		// role validation	
			System.out.println("enter your role");
		   String role=input.next();
			if(role.equals("admin")) {
				System.out.println("welcome admin");
			}
			else{
					System.out.println("not admin");
				}
		}
		else {
			System.err.println("username password are wrong");
		}
		
		input.close();
	
		
		
	}

}
