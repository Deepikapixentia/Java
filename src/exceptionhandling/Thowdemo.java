package exceptionhandling;

import java.util.Scanner;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Thowdemo {

	public static void main(String[] args) {
		System.out.println("Enter the browser you want to launch");
		Scanner input = new Scanner(System.in);
		String browser = input.next();
		switch (browser) {
		case "chrome":
			new ChromeDriver();
			break;

		case "firefox":
			new FirefoxDriver();
			break;

		case "edge":
			new EdgeDriver();
			break;

		default:
			// throw new IllegalArgumentException("Unexpected value: " + browser);

			try {
				throw new UnsupportedBrowserException();
			} catch (UnsupportedBrowserException e) {
				System.out.println(e.getMessage());
			}

		}
		System.out.println("End of Programe");
		input.close();

	}

}
