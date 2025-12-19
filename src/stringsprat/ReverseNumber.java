package stringsprat;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {

		System.out.println("Enter the number to be reversed ");
		Scanner input = new Scanner(System.in);
		int num = input.nextInt();
		numberToBereversed(num);

		input.close();

	}

	private static void numberToBereversed(int num) {

		int rev = 0;

		while (num > 0) {
			rev = rev * 10 + num % 10;
			num = num / 10;
		}
		System.out.println("The reverse of the number is " + rev);
	}

}
