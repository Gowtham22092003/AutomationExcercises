package TestScripts;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadRobotClass {
	
	public static void main(String[] args) throws AWTException {
		
		
		WebDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://the-internet.herokuapp.com/upload");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		WebElement uploadelement=driver.findElement(By.xpath("//input[@id='file-upload']"));
		
		uploadelement.click();
		
		StringSelection selection= new StringSelection("C:\\Users\\admin\\OneDrive\\Documents\\loginData.xlsx");
		
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
		
				
				
		Robot robo= new Robot();
		
		robo.keyPress(KeyEvent.VK_CONTROL);
		robo.keyPress(KeyEvent.VK_V);
		
		robo.keyRelease(KeyEvent.VK_V);
		robo.keyRelease(KeyEvent.VK_CONTROL);
		
		robo.keyPress(KeyEvent.VK_ENTER);
		
		robo.keyRelease(KeyEvent.VK_ENTER);
		
		
		
		
	
		
		System.out.println("File Uploaded Successfully");
		
		
	}

}
