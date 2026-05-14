package Udemy;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;


public class scrolling_webpages {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Users\\V89062891\\Desktop\\MySeleniumSetUp\\ChromeDriver\\chromedriver.exe");
		WebDriver driver;
		driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		// Scroll the browser 
		js.executeScript("window.scrollBy(0, 800)");
		Thread.sleep(5000);
		// Scroll the table inside the browser 
		// OR scroll the component
		js.executeScript("document.querySelector('.tableFixHead').scrollTop=5000");
		
		List <WebElement> values = driver.findElements(By.xpath("//table[@id='product']//tbody//tr/td[4]"));
		int sum = 0;
		for(int i = 0; i<values.size(); i++) {
			sum = sum + Integer.parseInt(values.get(i).getText());
		}
			System.out.println(sum);
			driver.findElement(By.xpath("//div[@class='totalAmount']"));
			int total = Integer.parseInt(driver.findElement(By.xpath("//div[@class='totalAmount']")).getText().split(":")[1].trim());
			
			 Assert.assertEquals(sum, total);
			

		
		
		
		

	}

}
