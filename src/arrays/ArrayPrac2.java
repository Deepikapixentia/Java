package arrays;

public class ArrayPrac2 {

	public static void main(String[] args) {
		
//public static int[] list= {10,20,30,40,50,60,70,80,90,100}; //Illegal modifier for parameter list; only final is permitted
		
	//	array method2
          int[] lis=new int[5]; // we will say how many values we wll give later
          System.out.println("The length of the array is: "+lis.length);
          System.out.println("The value of the array at 2nd index before :"+lis[2]);
          
        lis[0]=25;
        lis[1]=30;
        lis[2]=954;
        lis[3]=40;
        lis[4]=91;
//      lis[5]=395; //Index 5 out of bounds for length 5
//      lis[6]=485;
//      lis[4]="deepika"; //Type mismatch: cannot convert from String to int
       
        for(int i=0; i<lis.length; i++) {
        
     System.out.println("The value of the array at "+i+" index after intializing :"+lis[i]);
         
        }

	}  

}
