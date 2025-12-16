package constructorsprac;

// constructor chaining

/*Write a Java program to create a class called Student 
 * with instance variables studentId, studentName, and grade. 
 * Implement a default constructor and a parameterized constructor that takes all three instance variables. 
 * Use constructor chaining to initialize the variables. Print the values of the variables.
*/
public class Constructor_Student {
	int studentId;
	String studentName;
	String grade;
	
	
	public Constructor_Student() {
		// using this() am assigning the default values 
	//	this(0, "null","null"); 
		//without this also the default values will be assigned directly by java itself
	}
	
	public Constructor_Student(int studentId, String studentName, String grade) {
		this.studentId = studentId;
		this.studentName = studentName;
		this.grade = grade;
		
	}
	public static void main(String[] args) {
		
		// to print the default values 
		Constructor_Student c1=new Constructor_Student();
		int id = c1.studentId;
		System.out.println(id);
		String name = c1.studentName;
		System.out.println(name);
		String gr = c1.grade;
		System.out.println(gr);
				
		// to print the parameterized values
		
//Constructor_Student c2=new Constructor_Student(54,"Deepika", "");--student grade is

		Constructor_Student c2=new Constructor_Student(54,"Deepika", "A grade");
		System.out.println("student id is "+ c2.studentId);
		System.out.println("student name is "+c2.studentName);
		System.out.println("student grade is "+ c2.grade);
				
	}
}
