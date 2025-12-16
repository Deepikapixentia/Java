package collectionArray_prac;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorArrayListDemo {

	public static void main(String[] args) {
		List<String> al=new ArrayList<String>();		
		al.add("Deepika");
		al.add("Selenium"); 
		al.add("test");	
		al.add("element value");
		al.add("lakkamraju");
		
		
		System.out.println("using normal loop");
		
		for(int i=0; i<al.size(); i++) {
			System.out.println(al.get(i));
		}
		System.out.println("--------------------");
		System.out.println("using enhanced for loop");
		for(String enlop:al) {
			System.out.println(enlop);
		}
		
		Iterator <String> ite=al.iterator();
		System.out.println("--------------------");		
		System.out.println("using iterator");
		while(ite.hasNext()) {
			System.out.println(ite.next());
		}

	}

}
