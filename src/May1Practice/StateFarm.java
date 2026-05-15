package May1Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class StateFarm {
ChromeDriver driver;
	//Lauching application
@Test
	public void AutoQuote() throws InterruptedException {
		//Initialize the driver
		driver = new ChromeDriver();
		//opening website
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.statefarm.com");
		String Title =driver.getTitle();
		String URL =driver.getCurrentUrl();
		System.out.println("StateFarm Site Title is ="+Title );
		System.out.println("StateFarm Site URL is ="+ URL );
		Thread.sleep(3000);
		//Initiate the quote first page
		WebElement Dropdown =driver.findElement(By.id("popDropdownhomepage-quote"));
		Select select =new Select(Dropdown);
		select.selectByVisibleText("Auto");
		driver.findElement(By.id("quote-main-zip-code-inputhomepage-quote")).sendKeys("19709");
		driver.findElement(By.id("quote-submit-buttonhomepage-quote")).click();
		
		 //second page
		driver.findElement(By.xpath("//*[text()='Full name']/parent::*/input")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[text()='First name']/parent::*/input")).sendKeys("ddd");
		
		
	}
	
	
}
