package Pkg1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Video28_Explicitwait {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Users\\V89062891\\Desktop\\MySeleniumSetUp\\ChromeDriver\\chromedriver.exe");
		WebDriver driver;
		driver = new ChromeDriver();
		driver.get("https://seleniumpractise.blogspot.com/2016/08/how-to-use-explicit-wait-in-selenium.html");
		Thread.sleep(3000);
		
		WebElement button = driver.findElement(By.xpath("//button[text()= 'Click me to start timer']"));
		button.click();
		
		WebElement findtext = driver.findElement(By.xpath("//p[@id='demo']"));
		
		// Implementing the Explicit Wait
		
		WebDriverWait obj1 = new WebDriverWait(driver,20);
		obj1.until(ExpectedConditions.textToBePresentInElement(findtext, "WebDriver"));
		
		System.out.println("Text in the element :" + findtext.getText());
		driver.close();

	}

}
