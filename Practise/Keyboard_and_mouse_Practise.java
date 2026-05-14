package Practise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Keyboard_and_mouse_Practise {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Users\\V89062891\\Desktop\\MySeleniumSetUp\\ChromeDriver\\chromedriver.exe");
		WebDriver driver;
		driver = new ChromeDriver();
		driver.get("https://vinothqaacademy.com/mouse-event/");
		Thread.sleep(3000);
		
		Actions action = new Actions(driver);
		
		WebElement button = driver.findElement(By.xpath("//button[@id='doubleBtn']"));
		action.doubleClick(button).perform();
		Thread.sleep(5000);
		
		WebElement rightbutton = driver.findElement(By.xpath("//button[text()='Right Click Me']"));
		action.contextClick(rightbutton).perform();
		Thread.sleep(5000);
		
		
		
		//Source Element to Drag
		WebElement draganddrop = driver.findElement(By.xpath("//div[@id='dragItem']"));
		
		// Target Elemnt to drop 
		
		WebElement droptraget = driver.findElement(By.xpath("//div[@id='dropZone']"));
		Thread.sleep(3000);
		
		//Perform drag and drop action
		
		action.dragAndDrop(draganddrop, droptraget).perform();
		Thread.sleep(5000);
		 
		
		System.out.println("Right click button action is performed :" + rightbutton);
		
		// Perform hover action
		WebElement hover = driver.findElement(By.xpath("//div[@id='tooltipTarget']"));
		action.moveToElement(hover).perform();
		Thread.sleep(4000);
		
		// Slider  
		WebElement slider = driver.findElement(By.xpath("//div[@id='sliderFill']"));
		action.clickAndHold(slider).moveByOffset(100, -80).release().perform();
		Thread.sleep(4000);
		
		driver.close();
		
		
	}

}
