package controlflow_decisionmakingstatements;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SwitchAssessment {

	// browser launch 
	
	public static void main(String[] args) {
		// for edge browser need to give the path
		 System.setProperty("webdriver.edge.driver", 
		            "C:\\Users\\dlakkamraju\\Downloads\\edgedriver_win64\\msedgedriver.exe");
		
		String browser="edge"; // use scanner as well
		
	switch(browser){
	
   case "chrome":
	 new ChromeDriver();
		System.out.println("chrome browser launched");
		break;
		
	case "edge":
	 new EdgeDriver();
	    System.out.println("edge browser launched");
     	break;
	
	case "firefox": new FirefoxDriver();
		System.out.println("firefox browser is launched");
		break;
		
	default:
		System.out.println("invalid browser choosen");
		
	}
// need to add the Selenium jar file to build path
}
}
