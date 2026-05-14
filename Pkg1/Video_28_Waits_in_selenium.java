package Pkg1;

import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Video_28_Waits_in_selenium {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Users\\V89062891\\Desktop\\MySeleniumSetUp\\ChromeDriver\\chromedriver.exe");
		WebDriver driver;
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/browser-windows");
		Thread.sleep(3000);
		
		// Handle of the window
		
		String parentwindow = driver.getWindowHandle();
		System.out.println("Parent window handle is :" + parentwindow);
		
		for(int i =0; i<=5; i++) {
			WebElement newwindowhandle = driver.findElement(By.xpath("//button[@id='windowButton']"));
			newwindowhandle.click();
			
		}
		
		Set <String> handleset = driver.getWindowHandles();
		System.out.println("All handle including parent :" +handleset);
		
		for(String handle:handleset) {
			
			if(!(handle.equals(parentwindow))) {
				driver.switchTo().window(handle);
				driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
				Thread.sleep(3000);
				driver.close();
			}
		}
		
		
		driver.switchTo().window(parentwindow);
		driver.close();


	}

}
