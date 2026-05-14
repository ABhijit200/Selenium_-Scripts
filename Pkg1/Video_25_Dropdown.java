package Pkg1;

import org.apache.fontbox.cff.FDSelect;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Video_25_Dropdown {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "D:\\Users\\V89062891\\Desktop\\MySeleniumSetUp\\ChromeDriver\\chromedriver.exe");
		WebDriver driver;
		driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/newtours/register.php");
		Thread.sleep(2000);
		WebElement dropdown = driver.findElement(By.xpath("//select[@name ='country']"));
		
		Select obj1 = new Select(dropdown);// Create the object of the class
		obj1.selectByValue("GREECE");// Use the object of the class
		
		
		// How to get all the option in a dropdown
		
		for(WebElement optionElement: obj1.getOptions()) {
			System.out.println(optionElement.getText());
		}
		
		driver.close();

	}

}
