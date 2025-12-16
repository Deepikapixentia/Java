package encapsulation;

public class Bank {

	//instance variable
//	public Double balance=10000.00;
//if i give public this balance will be used in all the class and sub packages in this package
//	to avoid it we should use the private assess specifier
	
	private Double balance = 10000.50;
	// when i use private this variable is not used in any other classes and get the error
	// error -- The field Bank.balance is not visible
	
	// but i want to use this variable in customer class and stop in hacker class 
// for that we can create a public method and use this variable values and use it in other classes
	// by using setters and getters 
	
	
	public Double getbalance(int pin) {
// now we can use getbalance to call the balance value
		// for validation we can add pin like that
		if (pin==987) {			
			System.out.println("customer balance is " + balance);
			return balance;	
		}
		
		else {
		System.out.println("Incorrect pin");
		return null;
		}
		
	}
	public void setbalance(Double deposit) {
	
		 balance= balance+deposit;	
		 System.out.println("total balance after deposit is " +balance);
	}
	
	public void setbalance1(Double withdraw) {
		balance = balance-withdraw;	
		 System.out.println("total balance after withdrow is " +balance);
	}
	
	
		
	
}
