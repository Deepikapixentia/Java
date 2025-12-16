package inheritance;

public class ParentClass {
	
	int x=20;
	String name , dept;
	int id,age;
	long phno;
	double sal;

		
	// method
	void empDetails() {
		
		System.out.println("The emp details of the PIXENTIA organization");
		 }
	
	void empDetails(String name,int id) {
		this.name=name;
		// without this name we are getting NULL in the 3&4 methods name results
		System.out.println("The employee name and ID are "+ name + " and " +id);
	}
	
	void empDetails(int age, long phno) {
		System.out.println(name+" age is "+age+ " and phone number is "+phno);
	}
	
	void empDetails(String dept, double sal) {
		System.out.println(name +" belongs to "+ dept+" department and the salary is "+sal);
		
	}
}
	
	

