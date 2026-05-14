package Practise;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Multiple_window_practise_2 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Users\\V89062891\\Desktop\\MySeleniumSetUp\\ChromeDriver\\chromedriver.exe");
		WebDriver driver;
		driver = new ChromeDriver();
		driver.get("https://vinothqaacademy.com/multiple-windows/");
		Thread.sleep(3000);
		
		//Handle Parent window key
		String Parentwindow = driver.getWindowHandle();
		System.out.println("The parent window handle key is:" +Parentwindow);
		
		for(int i =0; i<=5; i++) {
			WebElement newtab =driver.findElement(By.xpath("//button[@name='newbrowserwindow123']"));
			newtab.click();
		}
		
		Set<String> allwindowhandle = driver.getWindowHandles();
		System.out.println("Your all window handle keys is :" + allwindowhandle);
		
		for(String handle: allwindowhandle) {
			if(!(handle.equals(Parentwindow)));
			driver.switchTo().window(handle);
			driver.get("https://www.linkdeln.com");
			Thread.sleep(2000);
			driver.close();
		}
		

	}

}
