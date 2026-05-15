package May1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Util extends ElementLocator {
	
	
	public void dropDown(String dropdownData, WebDriver driver) {
		WebElement monthArrow = driver.findElement(By.xpath(month));
		monthArrow.click();
		
	}
	
	public void dropdownDataSelect(String dropdownDataSelect, WebDriver driver) {
		WebElement month = driver.findElement(By.xpath("//*[text()='"+dropdownDataSelect+"']"));
		month.click();
	}

}
