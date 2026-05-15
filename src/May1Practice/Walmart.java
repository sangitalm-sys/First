package May1Practice;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Walmart {
WebDriver driver;
@Test
	public void launchBrowser() {
		 driver = new ChromeDriver();
	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    // Maximize window
	    driver.manage().window().maximize();

	    // Open website
	    driver.get("https://www.walmart.com");

	}

	}


