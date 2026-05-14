package Practise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebooklogin {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Users\\V89062891\\Desktop\\MySeleniumSetUp\\ChromeDriver\\chromedriver.exe");
		WebDriver driver;
		driver = new ChromeDriver();
		driver.get("https://www.instagram.com/accounts/login/?hl=en");
		Thread.sleep(3000);
		WebElement mobile = driver.findElement(By.xpath("//input[@name='email']"));
		mobile.sendKeys("8268235708");
		Thread.sleep(3000);
		WebElement password = driver.findElement(By.xpath("//input[@name='pass']"));
		password.sendKeys("Abhijit@18");
		Thread.sleep(3000);
     	WebElement Button = driver.findElement(By.xpath("//span[text()='Log in']"));
     	Button.click();
		

	}

}
