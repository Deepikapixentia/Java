package mappract;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapPrac {

	public static void main(String[] args) {
		
		HashMap<Integer, String> hm=new HashMap<Integer, String>();
		hm.put(101, "deepika");
		hm.put(102, "Vamsi");
		hm.put(103, "Aradhana");
		hm.put(104, "Thanmay");
		hm.put(105, "FLM");
		
		System.out.println("size of the map is "+hm.size());
		System.out.println("all keys and values "+hm);
		System.out.println("collection of keys "+hm.keySet());
		System.out.println("entry set "+hm.entrySet());
		System.out.println(hm.entrySet());
		System.out.println("values "+hm.values());
		

        Set <Entry <Integer, String>> entries=hm.entrySet();
        for(Entry <Integer, String> en:entries) {
        	System.out.println(en.getKey() + " id user is "+ en.getValue());
        	
        }
		

	}

}
