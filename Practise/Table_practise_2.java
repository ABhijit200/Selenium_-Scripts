package Practise;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Table_practise_2 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Users\\V89062891\\Desktop\\MySeleniumSetUp\\ChromeDriver\\chromedriver.exe");
		WebDriver driver;
		driver = new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
		Thread.sleep(2000);
		
		List<WebElement> rowlist = driver.findElements(By.xpath("//table[@class='table table-striped mt-3']/thead/tr/th"));
		int noofrows = rowlist.size();
		System.out.println("Total no of rows in a table is :" + noofrows);
		
		List<WebElement> columnlist = driver.findElements(By.id("//table[@class='table table-striped mt-3']/tbody/tr/td"));
		int noofcolumns = columnlist.size();
		System.out.println("Total no of column in a table is: " + columnlist);
		
		for(int i = 1; i<=noofrows; i++) {
			for(int j = 1; j<=noofcolumns; j++) {
				WebElement totaltablecount = driver.findElement(By.id("//table[@class='table table-striped mt-3']/thead/tr/th["+ i+ "]/td[" + j +"]"));
				System.out.println(totaltablecount.getText());
			}
		}
		

	}

}
