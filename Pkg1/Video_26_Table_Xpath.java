package Pkg1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Video_26_Table_Xpath {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Users\\V89062891\\Desktop\\MySeleniumSetUp\\ChromeDriver\\chromedriver.exe");
		WebDriver driver;
		driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/web-table-element.php");
		Thread.sleep(2000);
		
		//Find the no of rows
		List <WebElement> rowlist = driver.findElements(By.xpath("//table[@class='dataTable']/tbody/tr"));
		int noofrows = rowlist.size();
		System.out.println("No of rows:" + noofrows);
		
		// Find the no of columns
		List <WebElement> columnlist = driver.findElements(By.xpath("//table[@class='dataTable']/thead/tr/th"));
		int noofcolumns = columnlist.size();
		System.out.println("No of columns:" + noofcolumns);
		
		for(int i = 1; i<=noofrows; i++) {
			for(int j = 1; j <=noofcolumns; j++) {
				
				WebElement tabecell = driver.findElement(By.xpath("//table[@class='dataTable']/tbody/tr["+ i + "]/td["+ j + "]"));
				System.out.println(tabecell.getText());
			}
			
		}

	}

}
