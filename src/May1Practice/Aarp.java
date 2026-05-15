package May1Practice;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;



public class Aarp extends util {
ChromeDriver driver;
String title;
String url;
@BeforeClass
public void launchBrowser() {
	 driver = new ChromeDriver();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    // Maximize window
    driver.manage().window().maximize();

    // Open website
    driver.get("https://appsec.aarp.org/mem");

    // Get title and URL
     title = driver.getTitle();
     url = driver.getCurrentUrl();
}
@Test
public void Register() throws InterruptedException, IOException {
        // Launch browser
        

        // Print results
        System.out.println("AARP Site Title is = " + title);
        System.out.println("AARP Site URL is = " + url);
        //Click on the register link
        driver.findElement(By.linkText("Register")).click();
        driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("sangitalm@gmail.com");
        driver.findElement(By.id("emailConfirm")).sendKeys("chankypandey@gmail.com");
        driver.findElement(By.id("complexPassword")).sendKeys("Hello123");
        driver.findElement(By.id("firstName")).sendKeys("Chanky");
        driver.findElement(By.id("simpleBirthday")).sendKeys("01/01/1987");
        //Country dropdown selection
        WebElement countydropdown =driver.findElement(By.id("country"));
        
        dropdown(countydropdown,"AFGHANISTAN");
        //ssss
        //Country dropdown ends
        driver.findElement(By.id("postalCode")).sendKeys("08837");
        
        // Find checkbox
        WebElement checkbox = driver.findElement(By.xpath("//*[@id='tos']"));
       
        if(!checkbox.isSelected()) {
        	 checkbox.click();
        }
        
        WebElement hepText = driver.findElement(By.xpath("(//*[@class='info__icon\'])[1]"));
        
        useaction(hepText,driver);    
        
        WebElement hepText1= driver.findElement(By.xpath("//*[text()='Your date of birth helps identify you correctly if others share your name.']"));
         hepText1.getText();
         System.out.println(hepText1);
      //*[text()='Your date of birth helps identify you correctly if others share your name.']
         
         //Helptext2 check.
        
         WebElement helptext2 =driver.findElement(By.xpath("//*[@id='password-tooltip']/div/div"));
        useaction(helptext2,driver);
         
         WebElement msg2 =driver.findElement(By.xpath("(//*[contains(text(),'secure password')])[1]"));
         Thread.sleep(3000);
         msg2.getText();
          System.out.println(msg2.getText());
          
          screenshot(driver);
                  // Close browser
        //driver.quit();
    
}
    
}
