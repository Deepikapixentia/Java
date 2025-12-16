package encapsulation;

//Write a Java program to create a class called Employee with private instance variables
//employee_id, employee_name, and employee_salary. 
//Provide public getter and setter methods to access and modify the id and name variables, 
//but provide a getter method for the salary variable that returns a formatted string.

public class Prac_Example {
	
	private int employeeid;
	private String employeename;
	private Double employeesalary;
	
	
	public void setemplID(int employeeid) {
		this.employeeid=employeeid;
	}
	public void getempID() {
		System.out.println("employee Id is "+ employeeid);
	}
	
	public void setempname(String employeename) {
		this.employeename=employeename;
	}
	public void getempname() {
		System.out.println("employee name is "+ employeename);
		
	}
	
	public void setempsal(Double employeesalary) {
		this.employeesalary=employeesalary;
	}
	public void getempsal() {
		System.out.println("employee salary is "+ employeesalary);
		System.out.printf("%.3f$", employeesalary);
		System.out.println();
		System.out.printf("$%.2f", employeesalary);
		
	}

	
	public static void main(String[] args) {
		Prac_Example pe=new Prac_Example();
		pe.setemplID(741);
		pe.getempID();
		pe.setempname("Deepika");
		pe.getempname();
		pe.setempsal(58472.0);
		pe.getempsal();
		
		
		
	}

}
