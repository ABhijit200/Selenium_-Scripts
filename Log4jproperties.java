import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Log4jproperties {

	public static void main(String[] args) throws InterruptedException {
		
		PropertyConfigurator.configure("log4j.properties");
		
		Logger objlogger = Logger.getLogger("devpinoyLogger");
		objlogger.info("Chrome browser has been started");
		System.setProperty("webdriver.chrome.driver", "D:\\Users\\V89062891\\Desktop\\MySeleniumSetUp\\ChromeDriver\\chromedriver.exe");
		WebDriver driver;
		driver = new ChromeDriver();
		
		objlogger.info("Chrome will fetch the url");
		driver.get("www.https://google.com");
		driver.manage().timeouts().implicitlyWait(4, TimeUnit.SECONDS);
		
		objlogger.info("Maximize the browser");
		driver.manage().window().maximize();
		
		objlogger.info("Close the brwser");
		driver.close();
		
		
		
		
		

	}

}
