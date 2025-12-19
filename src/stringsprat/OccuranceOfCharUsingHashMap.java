package stringsprat;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class OccuranceOfCharUsingHashMap {

	public static void main(String[] args) {

		occuranceOfCharInString("deepika");

	}

	private static void occuranceOfCharInString(String str) {

		char[] ch = str.toCharArray();
	//	Map<Character, Integer> hmap = new HashMap<Character, Integer>();
		// to print the letters in given order use linked hashmap
		Map<Character, Integer> hmap = new LinkedHashMap<Character, Integer>();
		for (char c : ch) {
			if (hmap.containsKey(c)) {
				hmap.put(c, hmap.get(c) + 1);

			} else {
				hmap.put(c, 1);
			}
		}
		System.out.println(hmap);
		
		Set <Entry <Character, Integer>> entries=hmap.entrySet();
		
		for(Entry <Character, Integer> entry:entries) {
			System.out.println("The char "+ entry.getKey()+" is occured "+ entry.getValue()+" times");
		}
	}

}
