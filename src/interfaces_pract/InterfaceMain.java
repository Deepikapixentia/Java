package interfaces_pract;

public class InterfaceMain {

	public static void main(String[] args) {
		Football fb=new Football("Football class constructor");
		fb.Play();
		fb.Greet();
		fb.Version();
		
		System.out.println("\n-------------\n");
	//	System.out.println();	
		
		Volleyball vb=new Volleyball();
		vb.Play();
		vb.Greet();
		// no need to separate call the default constructor
		vb.Version();		
		System.out.println("\n-------------\n");
		Basketball bs=new Basketball();
		bs.Play();
		bs.Greet();
		bs.match();
		

	}

}
