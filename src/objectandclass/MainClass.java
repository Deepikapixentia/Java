package objectandclass;

public class MainClass {

	public static void main(String[] args) {
		
		ClassOne co =new ClassOne();
		// for default values
		System.out.println(co.name1);
		System.out.println(co.age);
		System.out.println(co.phno1);
		
		// for user defined values
		co.name1="Sivamani";
		co.age= 25;
		co.phno1 = 9848022338L;
		System.out.println(co.name1);
		System.out.println(co.age);
		System.out.println(co.phno1);
		// to call the method code which is in ClassOne
		co.helloUser();
		
		// to call the SFM == no need to use new keyword in obj creation
		ClassOne co1 =ClassOne.create();
		
	
	}

}
