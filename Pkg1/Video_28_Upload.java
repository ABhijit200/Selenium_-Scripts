package Pkg1;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class Video_28_Upload {

	@SuppressWarnings("unused")
	public static void main(String[] args) throws InterruptedException, IOException {
		System.setProperty("webdriver.chrome.driver", "D:\\Users\\V89062891\\Desktop\\MySeleniumSetUp\\ChromeDriver\\chromedriver.exe");
		WebDriver driver;
		driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/upload/");
		Thread.sleep(3000);
		
		WebElement choosefile = driver.findElement(By.xpath("//input[@class='upload_txt']"));
		choosefile.sendKeys("D:\\Users\\V89062891\\Downloads\\Abhijit_CV.pdf");
		
		Thread.sleep(4000);
		
		WebElement checbox = driver.findElement(By.xpath("//input[@id='terms']"));
		checbox.click();
		
		WebElement button = driver.findElement(By.xpath("//button[@id='submitbutton']"));
		button.click();
		
		
		WebElement gettext = driver.findElement(By.xpath("//center[text() ='has been successfully uploaded.']"));
		System.out.println("The File is uploaded:" + gettext.getText());
		Thread.sleep(5000);
		
		// Cast the driver to TakesScreenshot
		TakesScreenshot ts = (TakesScreenshot) driver;
		
		// Create a new image File Using java File Class -- This is a blank file -- File - java
		File objectsourcefile = ts.getScreenshotAs(OutputType.FILE);
		
		// Capture the screenshot and save in to the object -- File -- java
		File objTargetfile = new File("D:\\Users\\V89062891\\Desktop\\New folder\\New folder.png");
		
		// Copy the capture source object to the file we use Files class by google api
		Files.copy(objectsourcefile, objTargetfile);
		
		driver.close();
		
		
		

	}

}
