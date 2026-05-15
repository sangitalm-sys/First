package ExampleXpath;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

public class StateFarm extends UtilityClass {
	

    public void testMethods() throws InterruptedException, IOException {
//page:01
        launchBrowser();
        dropDownSelection();
  //page:02
        page2(); 
        
    }
}
