package encapsulation;

public class ClockTimes {
	
	// instance variable
	private int hrs,min,sec;
	
	//method
	
	public void setHours(int hrs, int min, int sec) {
	//	hrs=hrs;
	//	min=min;
	//	sec=sec;    
	// the result is The current time is 0:0:0:
	// bcz the instance variable and local variable are for this we use this keyword	
		
		this.hrs=hrs;
		this.min=min;
		this.sec=sec;	// now the answer is The current time is 7:25:50:				
	}
	
	public void getHours() {
		System.out.println("The current time is "+ hrs+":"+min+":"+sec+":");
		
		// for date formatting
	//	System.out.printf("%02d:%02d:%02d", hrs,min,sec);
		// %02d - mean display 0 if the value is single digit like 02
		
		
	}		
	}
	
	


