package May1Practice;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class util {

	public void dropdown(WebElement element, String country) {
		Select select =new Select(element);
	    select.selectByVisibleText(country);
	    for (WebElement option : select.getOptions()) {
	        System.out.println(option.getText());
	    }
	    select.selectByIndex(2);
	}
	    public void screenshot(WebDriver driver) throws IOException {
	    	 TakesScreenshot ts = (TakesScreenshot) driver;

	         File srcFile = ts.getScreenshotAs(OutputType.FILE);

	         // Save screenshot
	         File destFile = new File("C:\\Screenshot\\page_screenshot.png");

	         FileHandler.copy(srcFile, destFile);

	         System.out.println("Page screenshot saved");
	    	       

	    }
	    public void useaction(WebElement element, WebDriver driver) {
	    	Actions action = new Actions(driver);
	        action.moveToElement(element).build().perform();
	    }
	    
	   


}
