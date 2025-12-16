package collectionArray_prac;

import java.util.HashSet;
import java.util.Set;

public class HashSetDemo {

	public static void main(String[] args) {
		
	Set<String> hs=new HashSet<String>();
	hs.add("deepika");
	hs.add("FLM");
	hs.add("Selenium");
	hs.add("QA");
	
	// duplicates are not allowed display the false
	System.out.println(hs.add("FLM"));
	System.out.println("The size of the set is :"+ hs.size());
	

//	to get the hashcode of the given element value
		
	System.out.println("deepika hashcode is :"+"deepika".hashCode()%16);
	System.out.println("FLM hashcode is :"+"FLM".hashCode()%16);
	System.out.println("Selenium hashcode is :"+"Selenium".hashCode()%16);
	System.out.println("QA hashcode is :"+"QA".hashCode()%16);
	
	// to print the values using the enhanced for loop
	
	for(String code:hs) {
		System.out.println(code);
	}

	}

}
