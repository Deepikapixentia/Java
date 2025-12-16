package objectandclass;

public class ClassOne {
			
	public String name1; // am making this public to use it in diff pac
	int age;
	long phno1;
	
     public void helloUser() {
	System.out.println("Hello "+ name1 +" Good Evening.....");
}
	// static factory method -- object creation method -2
     
     
     public static ClassOne create() {
    	 System.out.println("this is a SFM object method");
         return new ClassOne(); // classname will be used as return type
     }	 
}
	

