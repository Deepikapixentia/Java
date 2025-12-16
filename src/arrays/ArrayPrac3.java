package arrays;

public class ArrayPrac3 {

	public static void main(String[] args) {

		Object[] o = new Object[6];
// by using object class we can give all data types 				
		o[0] = "string values";
		o[1] = 'c';
		o[2] = 123;
		o[3] = 32.05;
		o[4] = 8412369701l;
		o[5] = true;

		for (int i = 0; i < o.length; i++) {
			System.out.println(o[i]);
		}
	}
}
