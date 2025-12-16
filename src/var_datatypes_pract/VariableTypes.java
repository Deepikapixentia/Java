package var_datatypes_pract;

public class VariableTypes {

	// courseID is a instance variable can be used by object
	// if i don't give any values then default values(0) will be assigned and displayed 
	
	//int courseID;
	int courseID = (258);//if we give public then we can use this var in other classes and packages
	
	// static variable - can be used in all the methods directly
	static String courseName = (" FLM ");
	
	public static void main(String[] args) {
		
		// simple code for user details
		
// the "name" is variable - as it declared inside the main method or any method it is called as local variable.
		
		String name = ("Deepika");
		
		System.out.println("username is "+ name);
//if we call the instance variable directly we will get this error "Cannot make a static reference to the non-static field courseID"
	//	System.out.println("The user course is" + courseID);	
	
		// to resolve this error we have to create a object and call the instance variable
		VariableTypes vaid= new VariableTypes();
		System.out.println("The user course is " + vaid.courseID);
		
		// calling the static variable
		System.out.println("User course name is "+ courseName);
		
		//calling the static var from another class 
		System.out.println(DataTypes_Pract.st1); 
		
	// calling the seconduser method in main method 
	// another method to call ---we can create an object for that method and call

	//	vaid.secondUser();
		secondUser();
		
		
	}
	
	// another method
	public static void secondUser() {
		// local variable
		String user2 = ("lakkamraju");
		System.out.println("Second User name is " + user2);
		
		// we have again call/create the object to call the instance variable
		VariableTypes vaid= new VariableTypes();
		System.out.println("Second user course is "+ vaid.courseID);
		
		// we can directly use the static variable in all the methods
		System.out.println("User course name is "+ courseName);
		// we con't get this data until we call this method in main method
		
	}

}
