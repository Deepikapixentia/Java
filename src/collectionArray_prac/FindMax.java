package collectionArray_prac;

import java.util.Arrays;

public class FindMax {

	public static void main(String[] args) {
		
		// array 
		int[] fm= {10, 20, 50,105, 100, 26};
		System.out.println("Array lenght is :"+fm.length);
		
	
		// for sorting the values
		Arrays.sort(fm);
	
		// printing the values in sort order
		for(int i=0; i<fm.length; i++) {
			System.out.println(fm[i]);
		}
		
		// getting the largest value
		System.out.println("largest from the given values is :"+fm[fm.length-1]);
		// lowest value
		System.out.println("lowest from the given values is :"+fm[0]);
	
		
		
		
		

	}

}
