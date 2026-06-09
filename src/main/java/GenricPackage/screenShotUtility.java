
package GenricPackage;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class screenShotUtility {
	
	
	public static void captureScreeenshot(WebDriver driver)  {
		
		TakesScreenshot ts= (TakesScreenshot)driver; 
		
		File temp=ts.getScreenshotAs(OutputType.FILE);
		
		File perm = new File("/Automation_Excercise/Screenshots");
		
		try {
			FileHandler.copy(temp, perm);
		} catch (IOException e) {
			
			e.printStackTrace();
		}
	}

}
