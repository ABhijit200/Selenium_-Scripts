package Practise;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Table_Practise {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Users\\V89062891\\Desktop\\MySeleniumSetUp\\ChromeDriver\\chromedriver.exe");
		WebDriver driver;
		driver = new ChromeDriver();
		driver.get("https://practice.expandtesting.com/dynamic-table");
		Thread.sleep(2000);
		
		// FInd the total no of rows in a table
		List<WebElement> rowlist = driver.findElements(By.xpath("//table[@class='table table-striped']/thead/tr/th"));
		int noofrows = rowlist.size();
		System.out.println("The no of rows in the table is:" + noofrows);
		
		//Find the total no of column in a table
		List<WebElement> columnlist = driver.findElements(By.xpath("//table[@class='table table-striped']/tbody/tr"));
		int noofcolumns = columnlist.size();
		System.out.println("The no of column in the table is :" + noofcolumns);
		
		for(int i = 1; i<=noofrows; i++) {
			for(int j = 1; j <=noofcolumns; j++) {
				WebElement tablecell = driver.findElement(By.xpath("//table[@class='table table-striped']/tbody/tr["+ i + "]/td["+ j +"]"));
				System.out.println(tablecell.getText());
			}
		}
		
		

	}

}
