package exceptionhandling;

import objectandclass.ClassOne;

public class Finallydemo {

	public static void main(String[] args) {

		int x = 10;
		int y = 2;
	//	int y=0; 

		ClassOne r = new ClassOne();

	//	r = null;
		r.name1 = "Deepika";

		try {
			System.out.println(x / y);
			System.out.println(x % y);
			System.out.println(r.name1);

		}

		catch (NullPointerException e) {
			System.out.println("r cant be assigned to null");
		}

		catch (Exception e) {
			System.out.println("we cant divide with 0");
		}

		finally {
			System.out.println("Finally block executed");
		}
		System.out.println("end of programe");
	}
}
