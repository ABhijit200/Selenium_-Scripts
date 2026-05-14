package Pkg1;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class Udemy_Fluent_wait {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D:\\Users\\V89062891\\Desktop\\MySeleniumSetUp\\ChromeDriver\\chromedriver.exe");
		WebDriver driver;
		driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
		WebElement button = driver.findElement(By.xpath("//button[text()='Start']"));
		button.click();
		
		// Implemeting the Fluent wait 
		
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(30)).pollingEvery(Duration.ofSeconds(3)).ignoring(NoSuchElementException.class);
		
		WebElement foo = wait.until(new Function<WebDriver, WebElement>(){
			public WebElement apply(WebDriver driver) {
				if(driver.findElement(By.xpath("//h4[text()='Hello World!']")) != null) {
					return driver.findElement(By.xpath("//h4[text()='Hello World!']"));
					
				}
				else
					return null;
				
			}
			
		});
		System.out.println(driver.findElement(By.xpath("//h4[text()='Hello World!']")).getText());
		 

	}

}
