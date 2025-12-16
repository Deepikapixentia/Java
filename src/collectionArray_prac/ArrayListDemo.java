package collectionArray_prac;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {
		
		List al=new ArrayList();
		// as list is parent to array list so using that we can use array list as well
		
		System.out.println(al);
		al.add(10);
		al.add("deepika");
		al.add(3.36);
		al.add(8174258963l);
		al.add("deepika"); // we can give duplicates
		al.add('a');
		al.add("test");
		System.out.println(al.get(4));
		al.add(7, "seventh value");
//		al.add(78, "seventh value"); java.lang.IndexOutOfBoundsException: Index: 78, Size: 7
		al.add(4, "lakkamraju");		
		System.out.println(al.contains("dee"));
		System.out.println(al.get(4)); // get the value at 5th index
				
		System.out.println(al);
		System.out.println(al.size());
		al.remove(5);         // removes the 5th index value
		al.remove(3.36);       // removes that value
		System.out.println(al);
		System.out.println(al.size());

	}

}
