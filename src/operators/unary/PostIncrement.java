package operators.unary;

public class PostIncrement {

	public static void main(String[] args) {
         int x=10;	
         
         int b;
     	
     	int c;
     	
     	b=x++ + x++; // x10 + update to 11 =21
     	System.out.println(b);
     	
     	c=b++; //b=21 then update to 22
     	
     	System.out.println(b);
     	System.out.println(c);
		
	}

}
