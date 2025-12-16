package collectionArray_prac;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo2 {

	public static void main(String[] args) {
		
		List<String> al=new ArrayList<String>();
		// as list is parent to array list so using that we can use array list as well
		
		System.out.println(al);
//al.add(10);The method add(int, String) in the type List<String> is not applicable for the arguments (int)
		al.add("deepika");		
		al.add("Selenium"); 
		al.add("test");	
		al.add("element value");
		al.add("element value");
		al.add(4, "lakkamraju");
		
		
		System.out.println(al);
		System.out.println(al.size());
		System.out.println(al.contains("dee"));
		System.out.println(al.get(4)); 
					
		al.remove(3);     
		System.out.println(al);
		System.out.println(al.size());
	

	}

}
