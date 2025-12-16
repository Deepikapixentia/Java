package arrays;

public class ArrayPrac1 {

	public static void main(String[] args) {
		
//public static int[] list= {10,20,30,40,50,60,70,80,90,100}; //Illegal modifier for parameter list; only final is permitted
		
	//	array method1
          int[] li= {10,20,30,40,50,60,70,80,90,100};
          System.out.println("The length of the array is: "+li.length);
          System.out.println("the value of the array at 5th index is :"+li[5]);
          
          for(int i=0; i<li.length; i++) {
        	  System.out.println("The array value at " + i+" idex is......");
        	  System.out.println(li[i]);
          }
         
          

	}

}
