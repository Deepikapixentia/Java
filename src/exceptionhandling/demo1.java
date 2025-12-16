package exceptionhandling;



import objectandclass.ClassOne;

public class demo1 {

	
	public static void main(String[] args) {
	
		// Compiler error Type mismatch: cannot convert from String to int
		//	int i="deepika";
			
		int x=10;
		int y=2; 
//		int y=0; //java.lang.ArithmeticException: / by zero
		
		ClassOne r= new ClassOne();
	//	r = null;
		//java.lang.NullPointerException: Cannot read field "name1" because "r" is null	
		
		try {
		System.out.println(x/y);
		System.out.println(x%y);
		System.out.println(r.name1);
	
		}
		
		catch(NullPointerException e) {
			System.out.println("r cant be assigned to null");
		}	
		
		catch(Exception e) {
			System.out.println("we cant divide with 0");
		}

//			catch(NullPointerException e) {
//Unreachable catch block for NullPointerException. It is already handled by the catch block for Exception
// we should follow the exception hierarchy	child to parent so moving it to top 
// here exception is the parent class and null pointer, arithmetic etc are methods of exception class
//		}
	try {	
		int[] i=new int[3];
		i[0]=10;
		i[1]=20;
		i[2]=30;
		i[3]=40; // java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
	}
	
	catch(ArrayIndexOutOfBoundsException e) {
		System.out.println("remove the 4th index value");
	}
 
		System.out.println("program end");
		
	}

}
