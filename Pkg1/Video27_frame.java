package Pkg1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Video27_frame {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Users\\V89062891\\Desktop\\MySeleniumSetUp\\ChromeDriver\\chromedriver.exe");
		WebDriver driver;
		driver = new ChromeDriver();
		driver.get("http://demo.guru99.com/test/guru99home/");
		Thread.sleep(3000);
		// Go inside the frame
		
		driver.switchTo().frame("a077aa5e");
		
		WebElement frames = driver.findElement(By.xpath("//img[@src='Jmeter720.png']"));
		frames.click();
		
		// Come out of the frame
		
		driver.switchTo().defaultContent();
		WebElement emailinput = driver.findElement(By.xpath("//input[@type='text']"));
		emailinput.sendKeys("abhijitthaku9594@gmail.com");
		

	}

}
