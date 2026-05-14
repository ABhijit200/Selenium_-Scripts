package Pkg1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test4 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Users\\V89062891\\Desktop\\MySeleniumSetUp\\ChromeDriver\\chromedriver.exe");
		WebDriver driver;
		driver = new ChromeDriver();
		Thread.sleep(5000);
		driver.get("https://demoqa.com/text-box");
		Thread.sleep(2000);
		WebElement fullname = driver.findElement(By.xpath("//label[@id='userName-label']/following::input[1]"));
		//label[@id='userEmail-label']/preseding::input[1]  //This is for preceding
		fullname.sendKeys("Abhijit Thakur");
		Thread.sleep(2000);
		WebElement Emaail = driver.findElement(By.xpath("//input[@id='userEmail']"));
		Emaail.sendKeys("abhijitthakr9594@gmail.com");
		Thread.sleep(2000);
		WebElement Currenetadress = driver.findElement(By.xpath("//textarea[contains(@id, 'curr')]"));//IN this X path we use the Contain Xpath
		Currenetadress.sendKeys("Akshardham New Delhi");
		Thread.sleep(2000);
		WebElement Pernementadress = driver.findElement(By.xpath("//textarea[contains(@id, 'per')]"));
		Pernementadress.sendKeys("Kharghar hills navi mumbai");
		Thread.sleep(2000);
		
		WebElement button = driver.findElement(By.xpath("//button[text()='Submit']"));
		button.click();
		
		

	}

}
