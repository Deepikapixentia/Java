package operators.unary;

public class PrePostIncrements {

	public static void main(String[] args) {
		
		int x=10;
		
		//pre
		System.out.println(x); //10
		System.out.println(++x); //11
		System.out.println(--x); //10
		
		//post
		System.out.println(x); //10
		System.out.println(x++); //10 but increased to 11
		System.out.println(x--); //11
		System.out.println(x--); //10
		
	}

}
