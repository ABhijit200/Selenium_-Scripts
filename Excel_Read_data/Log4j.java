package Excel_Read_data;

import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Log4j {

	public static void main(String[] args) throws InterruptedException {
		
		PropertyConfigurator.configure("log4j.properties");
		
		Logger objlogger = Logger.getLogger("devpinoyLogger");
		
		objlogger.info("Started Chrome driver server");
		
		System.setProperty("webdriver.chrome.driver", "D:\\Users\\V89062891\\Desktop\\MySeleniumSetUp\\ChromeDriver\\chromedriver.exe");
		
		WebDriver driver;
		objlogger.info("Starting the browser");
		driver = new ChromeDriver();
		Thread.sleep(5000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		objlogger.info("Maximixing the browser");
		driver.manage().window().maximize();
		
		objlogger.info("Starting the application URL");;
		Thread.sleep(5000);
		driver.get("https://demoqa.com/text-box");
		
		String title = driver.getTitle();
		Thread.sleep(5000);
		objlogger.info("Title of the page is:" + title);
		objlogger.info("Closing the browser");
		
		driver.close();

	}

}
