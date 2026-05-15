package May1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

//Sangita

public class Facebook {
	WebDriver driver;
	Util util;
	@BeforeClass
	public void browserLaunch() {
		util = new Util();
		 driver = new ChromeDriver();
		driver.get("https://facebook.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}
	//@Test (priority = 2)
	public void f1() {
		
		driver.manage().window().maximize();
		driver.findElement(By.name("email")).sendKeys("ssss");
		driver.findElement(By.id("_R_66mkqsr9pb6amH1_")).sendKeys("Sangita");
		
		
		
	}
	@Test(priority = 1)
	public void createNewAccount() throws InterruptedException {
		
		Thread.sleep(3000);
		
		WebElement birthday = driver.findElement(By.xpath("//*[text()='Create new account']"));
		birthday.click();
		
		//WebElement monthArrow = driver.findElement(By.xpath("//*[text()='Month']/parent::*/div"));
		//monthArrow.click();
		util.dropDown("Month",driver);
		
		util.dropdownDataSelect("January",driver);
		
		util.dropDown("Day",driver);
		
		util.dropdownDataSelect("4",driver);
		
		util.dropDown("Year",driver);
		
		util.dropdownDataSelect("2026",driver);
		//WebElement month = driver.findElement(By.xpath("//*[text()='January']"));
		//month.click();
	}
	
	
}
