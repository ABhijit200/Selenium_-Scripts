package Pkg1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test3 {

	public static void main(String[] args) throws InterruptedException {
		
		
		System.setProperty("webdriver.chrome.driver", "D:\\Users\\V89062891\\Desktop\\MySeleniumSetUp\\ChromeDriver\\chromedriver.exe");
		WebDriver driver;
		driver = new ChromeDriver();
		Thread.sleep(5000);
		driver.get("https://demoqa.com/links");
		Thread.sleep(5000);
		WebElement homelink = driver.findElement(By.linkText("Home"));
		homelink.click();
		Thread.sleep(5000);
		driver.navigate().back();
		Thread.sleep(5000);
		WebElement Home5nXchPartiallink = driver.findElement(By.partialLinkText("5nXch"));
		Home5nXchPartiallink.click();
		
	}
}
