package Pkg1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Video_25_Alert {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Users\\V89062891\\Desktop\\MySeleniumSetUp\\ChromeDriver\\chromedriver.exe");
		WebDriver driver;
		driver = new ChromeDriver();
		driver.get("https://demoqa.com/alerts");
		Thread.sleep(2000);
		WebElement alert = driver.findElement(By.xpath("//button[@id='promtButton' and @type='button']"));
		alert.click();
		Thread.sleep(2000);
		Alert objalert = driver.switchTo().alert();          //Accept or dismiss the alert
		Thread.sleep(5000);
		objalert.sendKeys("Abhijit Thakur");
		Thread.sleep(5000);
		objalert.accept();
		
		

	}

}
