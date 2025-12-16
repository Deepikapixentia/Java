package operators;

public class AssignmentOperators {

	public static void main(String[] args) {
		int x= 10;
		int y=5;
		
		System.out.println(x+=y); //x = x + y; x=10 >15
		System.out.println(x-=y); //x=15 >10
		System.out.println(x/=y); //x=10 >2 quotient
		System.out.println(x%=y); //X=2 > remainder 
		//5 does not go into 2 even once (since 2 is smaller than 5).
        //So the quotient is 0, and the remainder is 2 itself.
		System.out.println(x*=y); //x=2 >10		
		System.out.println(x>>=y); // 0 00001010 >> 5 = 00000000  (as all bits shift out) output 0
		System.out.println(x<<=y); // 0

	}

}
