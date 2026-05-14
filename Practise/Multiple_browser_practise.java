package Practise;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Multiple_browser_practise {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Users\\V89062891\\Desktop\\MySeleniumSetUp\\ChromeDriver\\chromedriver.exe");
		WebDriver driver;
		driver = new ChromeDriver();
		driver.get("https://vinothqaacademy.com/multiple-windows/");
		Thread.sleep(3000);
		
		// Handle of the window
		String parentwindow = driver.getWindowHandle();
		System.out.println("Parent window handle key is :" + parentwindow );
		
		for(int i =0; i<=5; i++) {
			WebElement newtab = driver.findElement(By.xpath("//button[text()='New Browser Window']"));
			newtab.click();
			
		}
		
		Set <String> getalltabhandle = driver.getWindowHandles();
		System.out.println("We will get all window handle including parent:" + getalltabhandle);
		
		for(String handle : getalltabhandle) {
			if(!(handle.equals(parentwindow)));
			driver.switchTo().window(handle);
			driver.get("https://www.google.com");
			Thread.sleep(3000);
			driver.close();
		}
		
		
		
		

	}

}
