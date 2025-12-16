package inheritance;

public class Employee extends Person {
	
	int employeeId;
	String jobTitle;
	
	public Employee(String firstName, String lastName, int employeeId, String jobTitle) {
        super(firstName, lastName); 
        this.employeeId = employeeId;
        this.jobTitle = jobTitle;
    }
	
//	void getEmployeeId() {
//		System.out.println("employee id is "+ employeeId);
//		
//	}
	  int getEmployeeId() {
	        return employeeId;
	    }
//	void getLastName() {
//		String LastName=lastName+" "+"("+jobTitle+")";
//		System.out.println("Person latest last name is "+ LastName);
//		}
	
	 String getLastName() {
	        return lastName + " (" + jobTitle + ")";
	    }	 	
	
	public static void main(String[] args) {
		Employee em=new Employee("Deepika","Lakkamraju",308,"QA Engineer");
		
		// Print each value separately
	    System.out.println("First Name: " + em.getFirstName());
	    System.out.println("Last Name with Job Title: " + em.getLastName());
	    System.out.println("Employee ID: " + em.getEmployeeId());
	//    in single line
	//	System.out.println(em.getFirstName() + " " + em.getLastName() + " " + em.getEmployeeId());
	// to get the result in single the names methods should have return types
		
	    System.out.println("Full Info: " + em.getFirstName() + " " + em.getLastName() + " ID: " + em.getEmployeeId());
	    
	}

	}


