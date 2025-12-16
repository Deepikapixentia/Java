package collectionArray_prac;


import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;


public class IteratorSetListDemo {

	public static void main(String[] args) {
			Set<String> s=new HashSet<String>();	
		s.add("Deepika");
		s.add("Selenium"); 
		s.add("test");	
		s.add("element value");
		s.add("lakkamraju");
		
		
	
		System.out.println("--------------------");
		System.out.println("using enhanced for loop");
		for(String enlop:s) {
			System.out.println(enlop);
		}
		
		Iterator <String> ite=s.iterator();
		System.out.println("--------------------");		
		System.out.println("using iterator");
		
		while(ite.hasNext()) {
			System.out.println(ite.next()); 
			
		}
	//	another method
		Iterator <String> ite2=s.iterator();
		System.out.println("--------------------");		
		System.out.println("using iterator another method");
		while(ite2.hasNext()) {
			String st2=ite2.next();
			System.out.println(st2); 
		}
		//another method
		Iterator <String> ite3=s.iterator();
		System.out.println("--------------------");		
		System.out.println("using iterator");
		
		while(ite3.hasNext()) {
		ite3.next();// java.util.NoSuchElementException & ans = test and Deepika only 
// bcz we have given next 2 times so initial element skipped 2nd value came, 3rd skipped ect once reached the last value got exception
			System.out.println(ite3.next()); 
			
		}

	}

}
