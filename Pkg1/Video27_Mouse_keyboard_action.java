package Pkg1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Video27_Mouse_keyboard_action {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Users\\V89062891\\Desktop\\MySeleniumSetUp\\ChromeDriver\\chromedriver.exe");
		WebDriver driver;
		driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		Thread.sleep(3000);
		WebElement searchbyicon = driver.findElement(By.xpath("//div[@class='nDcEnd']"));
		
		// Create a object of action class
		Actions obj1 = new Actions(driver);
		//Method to perform mouse action
		obj1.moveToElement(searchbyicon).build().perform();
		
		WebElement googlesearchbox = driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
		googlesearchbox.sendKeys("Selenium");
		
		//Keyboard Actions - methods of Action class
		
		for(int i =0; i<=9; i++) {
			Thread.sleep(1000);
			obj1.sendKeys(Keys.ARROW_DOWN).build().perform();
			
		}
		for(int j =0; j<=9; j++) {
			Thread.sleep(1000);
			obj1.sendKeys(Keys.ARROW_UP).build().perform();
		}
		
		obj1.sendKeys(Keys.ENTER).build().perform();
		

	}

}
