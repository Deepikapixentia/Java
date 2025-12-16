package controlflow_loopingstatements;

import java.util.ArrayList;
import java.util.List;

public class EnhancedForLoop {

	public static void main(String[] args) {
		
		List<String> al=new ArrayList<String>();			
		al.add("deepika");		
		al.add("Selenium"); 
		al.add("test");	
		al.add("element value");
		al.add("lakkamraju");
	
	// normal for loop	
		
		for(int i=0; i<al.size();i++) {
			System.out.println(al.get(i));
		}
		
		System.out.println("---------------------------");
   // enhanced for loop
		
		for(String j:al) {
			System.out.println(j);
		}

	}

}
