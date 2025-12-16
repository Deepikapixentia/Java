package arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TwoDimArrayAss {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://chasma-novo-dev.azurewebsites.net/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		System.out.println("login page "+driver.getTitle());

		String[][] s = new String[2][2];
		s[0][0] = "bdatla@pixentia.com";
		s[0][1] = "Test123$";
		s[1][0] = "dlakkamraju@pixentia.com";
		s[1][1] = "Test123$";

		for (int i = 0; i < s.length; i++) {

			driver.findElement(By.xpath("/html/body/app-root/div/div/app-login/div/div[2]/form/div[1]/input"))
					.sendKeys(s[i][0]);

			Thread.sleep(1000);

			driver.findElement(By.xpath("/html/body/app-root/div/div/app-login/div/div[2]/form/div[2]/div/input"))
					.sendKeys(s[i][1]);

			Thread.sleep(1000);

			driver.findElement(By.xpath("/html/body/app-root/div/div/app-login/div/div[2]/form/button")).click();

			System.out.println("successfully login with "+s[i][0]);
			Thread.sleep(6000);
			System.out.println(driver.getTitle());
			
			driver.findElement(By.linkText("Logout")).click();
			System.out.println("successfully logout with "+s[i][0]);
			System.out.println(driver.getTitle());

		}
		driver.quit();

	}

}
