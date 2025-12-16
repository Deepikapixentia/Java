package inheritance;

/*Write a Java program to create a class known as Person 
with methods called getFirstName() and getLastName(). 
Create a subclass called Employee that adds a new method named getEmployeeId() 
and overrides the getLastName() method to include the employee's job title.
*/

public class Person {
	String firstName;
	String lastName;
	
	public Person(String firstName, String lastName) {
	    this.firstName = firstName;
	    this.lastName = lastName;
	}
	/*
	 * void getFirstName() { 
	 * // this.firstName=firstName;
	 * System.out.println("Person first name "+ firstName);
	 *  } 
	 *  
	 *  void getLastName() {
	 * // this.lastName=lastName; 
	 * System.out.println("Person last name "+ lastName);
	 *  }
	 */
	
	 String getFirstName() {
	        return firstName;
	    }

	    String getLastName() {
	        return lastName;
	    }

}
