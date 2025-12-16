package controlflow_decisionmakingstatements;

import java.util.Scanner;

public class NestedIf2 {

//Given a year and a month number, check if it’s a leap year. 
//	Then, based on that, print the number of days in that month."	

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.println("Enter the year");
		int year = input.nextInt();
		

		if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
			System.out.println("Enter the month");
			int month = input.nextInt();
			

			if (month <= 12 && month == 2) {
				System.out.println("month is 2 and no of days are 29");
			}

//1-7 months Odd months → 31 days (1, 3, 5, 7) Even months → 30 days
//8-12 months Even months → 31 days (8, 10, 12) Odd months → 30 days.			
	else if ((month <= 7 && month != 2 && month % 2 != 0) || (month >= 8 && month % 2 == 0)) {
	    	// 1-7 odd(1,3,5,7) 31days                          8-12 even(8,10,12) 31days
	System.out.println("No of day days are 31");
			}

	else if ((month <= 7 && month != 2 && month % 2 == 0) || (month >= 8 && month % 2 != 0)) {
			// 1-7 even(4,6) 30days                      8-12 odd(9,11) 30days
	System.out.println("No of day days are 30");
			}
			
	else {						
	System.out.println("enter valid month");
			}

		}
	else {
	System.out.println("Entered year is not a leap year");
			
		}

		input.close();
	}

}
