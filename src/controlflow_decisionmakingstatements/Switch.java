package controlflow_decisionmakingstatements;

public class Switch {

	public static void main(String[] args) {
		
		//local variable
		char x='a';
		
		switch(x)
		{
		case 'a': System.out.println("Hi");
		            break;
		            
		case 'b': System.out.println("Hello");
        			break;
        default: System.out.println("bye");		
		}
	}	
}
