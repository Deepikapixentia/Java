package exceptionhandling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class ThrowsDemo {

	public static void main(String[] args) throws  InterruptedException {

		// we can use throws and try catch - try catch is more suitable
		Thread.sleep(3000); // throws InterruptedException
		
		try {
			FileInputStream f =new FileInputStream("C:\\Users\\dlakkamraju\\OneDrive-Pixentia\\Pictures\\Camera Roll");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
//Unhandled exception type - FileNotFoundException 

	}

}
