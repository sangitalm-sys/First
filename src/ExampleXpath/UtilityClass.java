package ExampleXpath;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class UtilityClass extends Util  {

	private static final String FileUtils = null;
	Util util = new Util();
	WebDriver driver;
	WebElement dropdown1;
	

	@BeforeTest
	public void launchBrowser() {// Browser and website launch starts
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// Maximize window
		driver.manage().window().maximize();
		// Open website
		driver.get("https://www.statefarm.com");
	}// Browser and website launch starts

	@Test
	public void dropDownSelection() throws InterruptedException, IOException {
		WebElement dropdown = driver.findElement(By.id("popDropdownhomepage-quote"));
		Thread.sleep(3000);
		util.dropwdown(dropdown,"Auto");
		
		util.dropdownFileWrite(dropdown, "Auto");
		driver.findElement(By.id("quote-main-zip-code-inputhomepage-quote")).sendKeys("19709");
		driver.findElement(By.id("quote-submit-buttonhomepage-quote")).click();
	}
	@Test
	public void page2() throws InterruptedException, IOException {
	//Basic info button
		
		//driver.findElement(By.id("buttonId")).click();
		
		screenshot(driver);
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//*[@data-icon='chevron_24']")).click();
		Thread.sleep(3000);
		WebElement element = driver.findElement(By.xpath("//*[text() ='Full name']"));
		 JavascriptExecutor js =(JavascriptExecutor) driver;

		        js.executeScript(
		            "arguments[0].scrollIntoView({block:'center'});",
		            element
		        );
		        js.executeScript("arguments[0].click();", element);
		        Thread.sleep(3000);
		driver.findElement(By.xpath("//*[text() ='First name']/following-sibling::*")).sendKeys("Meera");
		driver.findElement(By.xpath("//*[@id ='primaryNamedInsured.middleInitialundefined']")).sendKeys("Ms.");
		driver.findElement(By.xpath("//*[text() ='Last name']/following-sibling::*")).sendKeys("Meera");
	     WebElement dropdown1 =driver.findElement(By.id("primaryNamedInsured.suffixundefined"));
	     dropdownFileWrite(dropdown1,"Sr");
         Select select1=new Select(dropdown1);
         select1.selectByContainsVisibleText("Sr");
         List<WebElement> list =select1.getOptions();
         for (WebElement option : list) {
         System.out.println(option.getText());
         }
		//ask how to use dropdwon generic code???
	    	    WebElement element1 = driver.findElement(By.xpath("//*[text() ='Home address']"));
	   		 JavascriptExecutor js1 =(JavascriptExecutor) driver;

	   		        js1.executeScript(
	   		            "arguments[0].scrollIntoView({block:'center'});",
	   		            element1
	   		        );
	   		        js1.executeScript("arguments[0].click();", element1);
	    driver.findElement(By.id("address-line1")).sendKeys("101 Patterson ct");  
	    driver.findElement(By.id("emailAddressundefined")).sendKeys("sangitalm@gmail.com");
	    //driver.findElement(By.id("primaryNamedInsured.dateOfBirth")).sendKeys("05-16-2026");
	    screenshot(driver); 
	    driver.findElement(By.id("agreeDisclaimerundefined")).click();
	    driver.findElement(By.id("applicantBtn")).click();
	    //applicantBtn
	     }
	     
	
	
		
	
	@AfterClass
	public void close() throws InterruptedException {
		
		Thread.sleep(4000);
		driver.close();
	}
	
}
