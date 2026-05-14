package Pkg1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test1 {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "D:\\Users\\V89062891\\Desktop\\MySeleniumSetUp\\ChromeDriver\\chromedriver.exe");
		WebDriver driver;
		driver = new ChromeDriver();
		Thread.sleep(5000);
		driver.get("https://www.linkedin.com/jobs/search/?currentJobId=4390751416&distance=25&f_TPR=a1775302079-&geoId=106442238&keywords=Quality%20Assurance%20Engineer&origin=JOB_ALERT_IN_APP_NOTIFICATION&originToLandingJobPostings=4330708611%2C4394405228%2C4397721121%2C4339289362%2C4347419485%2C4320872715&savedSearchId=15758816716");
		Thread.sleep(5000);
		driver.close();

	}

}
