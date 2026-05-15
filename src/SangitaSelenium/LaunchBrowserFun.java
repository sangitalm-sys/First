package SangitaSelenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LaunchBrowserFun {

	WebDriver driver ;
	
	@BeforeClass
	public void launchBrowser() {
		driver=new ChromeDriver();
		//driver =new EdgeDriver();
		
	}
	
	@AfterClass
	public void closeBrowser() {
		driver.close();
	}
			//ChromeBrowserLanching
		@Test
		public void ChromeDriver() {
		driver.get("https://www.google.com");
		driver.getTitle();
		driver.manage().window().maximize();
		}
		@Test
		//EdgeBrowser Lanching
        public void EdgeDriver() {
        	driver.get("https://www.google.com");
        	driver.getTitle();
    		driver.manage().window().maximize();
        }
}
