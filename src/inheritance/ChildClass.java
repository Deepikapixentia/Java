package inheritance;

public class ChildClass extends ParentClass {
	
	String org="phenomcloud";
// result The emp details of the pixentia organization
// we cant over ride the variables so change it to method or call the variable in this class
		
	void empDetails() {	
		
		System.out.println("The emp details of the PHENOMCLOUD organization");
		 }
	
	int x=10;
	
	// answer 10 in case 1
	
	
	public static void main(String[] args) {
		
//case-1 -- calling from child class --- overriding happened
	   
		//	ChildClass cc= new ChildClass();
		
		
// case-2 calling parent class -- no overriding happens bcz we didn't call the cclass
		
		//ParentClass cc= new ParentClass();
		
// case-3 calling parent with child ref  -- getting error Type mismatch: cannot convert from ParentClass to ChildClass
	
		//	ChildClass cc=new ParentClass();
		
		
//case-4 calling child with parent ref -- overriding happens but variable didn't changed _ 20
	
		ParentClass cc=new ChildClass();
		
		System.out.println(cc.x);
		cc.empDetails();
		cc.empDetails("Deepika", 451);
		cc.empDetails(24, 7412589306L);
		cc.empDetails("QA", 24158.258);
	
	}

}
