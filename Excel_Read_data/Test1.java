package Excel_Read_data;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test1 {

		public static void main(String[] args) throws InterruptedException, IOException {
			System.setProperty("webdriver.chrome.driver", "D:\\Users\\V89062891\\Desktop\\MySeleniumSetUp\\ChromeDriver\\chromedriver.exe");
			
			WebDriver driver;
			driver = new ChromeDriver();
			driver.get("https://demoqa.com/text-box");
			WebElement fullname = driver.findElement(By.id("userName"));
			fullname.sendKeys(Test2.getcellValue(2, 2));
			Thread.sleep(2000);
			WebElement email = driver.findElement(By.id("userEmail"));
			email.sendKeys(Test2.getcellValue(2, 3));
			Thread.sleep(2000);
			WebElement currentAddressText = driver.findElement(By.id("currentAddress"));
			currentAddressText.sendKeys(Test2.getcellValue(2, 4));
			Thread.sleep(2000);
			WebElement permanentAddresstext = driver.findElement(By.id("permanentAddress"));
			permanentAddresstext.sendKeys(Test2.getcellValue(2, 5));
			Thread.sleep(2000);
			WebElement Button = driver.findElement(By.xpath("//button[@id='submit' and @type= 'button']"));
			Button.click();


	}

}
