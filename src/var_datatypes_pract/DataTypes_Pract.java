package var_datatypes_pract;

public class DataTypes_Pract {
	
	// default values for the below data types using static or instance variables
	
	// byte b1; == Cannot make a static reference to the non-static field DataTypes_Pract.b1
	static byte b1;
	static short s1;
	static int i1;
	static long l1;
	static float f1;
	static double d1;
	static char c1;
	static boolean bo1;
	static String st1;
//public static String st1; -- to use this variable in another package then the variable must be public
	
	
	public static void main(String[]args) {
		
	// byte b= 128; == Type mismatch: cannot convert from int to byte
		byte b=127;
		
	//	short s= 32768; == Type mismatch: cannot convert from int to short
		short s= 32767;
	
    //	int i= 2147483648; == The literal 2147483648 of type int is out of range 
		int i= 2147483647;
		
    //	long l= 9223372036854775808; == The literal 9223372036854775808 of type int is out of range 
		long l= 9223372036854775807L;
		
	//	float f = 2.41708963; == Type mismatch: cannot convert from double to float
		float f = 2.41708963F; // ans - 2.4170897 ( roundoff)
		
		double d = 6.1478523697412589638668695621; // ans - 6.147852369741259
		
	//	char ch='deepika'; == Invalid character constant
		char ch='d';
		char ch1 = 97; // ASCII values
		char ch2 =65;  // ASCII values
		
		boolean bo= false;
		String st = "deepika";
		
		
		
		System.out.println(b);
		System.out.println(s);
		System.out.println(i);
		System.out.println(l);
		System.out.println(f);
		System.out.println(d);
		System.out.println(ch);
		System.out.println(ch1);
		System.out.println(ch2);
		System.out.println(bo);
		System.out.println(st);
		
		
	// for default values 
		
		System.out.println(DataTypes_Pract.b1);
		System.out.println(DataTypes_Pract.s1);
		System.out.println(DataTypes_Pract.i1);
		System.out.println(DataTypes_Pract.l1);
		System.out.println(DataTypes_Pract.f1);
		System.out.println(DataTypes_Pract.d1);
		System.out.println(DataTypes_Pract.c1);
		System.out.println(DataTypes_Pract.bo1);
		System.out.println(DataTypes_Pract.st1);
		
		
		
	}

}
