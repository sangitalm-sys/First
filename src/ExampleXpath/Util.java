package ExampleXpath;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class Util {

	
//This method select value from the dropdown
	public void dropwdown(WebElement dropdown, String text) throws IOException {
		Select select = new Select(dropdown);
		select.selectByContainsVisibleText(text);
		
	}
	//This method send dropdown option to file
	public void dropdownFileWrite(WebElement dropdown,String Text) throws IOException {
		Select select = new Select(dropdown);
		select.selectByContainsVisibleText(Text);
		BufferedWriter bw = new BufferedWriter(new FileWriter(new File("C:\\New folder\\dropdown.txt")));
		List<WebElement> list=select.getOptions();
		for (int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i).getText());
			bw.write(list.get(i).getText());
		}
		bw.close();
	}

	//Screenshot
	public void screenshot(WebDriver driver) throws IOException, InterruptedException {
	   	 Thread.sleep(3000);
		TakesScreenshot ts = (TakesScreenshot) driver;

	        File srcFile = ts.getScreenshotAs(OutputType.FILE);
	        //Save
	        LocalDateTime now = LocalDateTime.now();

	        System.out.println(now);
	        File destFile =new File("C:\\Screenshot\\\\page_screenshot"+now.getSecond()+".png");
	        FileHandler.copy(srcFile, destFile);
	        System.out.println("Page screenshot saved check screenshot folder at C://");
	}  
	

}