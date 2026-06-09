package TestScripts;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class WebTable {
	
	public static void main(String[] args) {
		
	
		ChromeOptions options= new ChromeOptions();
		options.addArguments("start-maximized");
		options.addArguments("--disable-popup-blocking");
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://vinothqaacademy.com/webtable/");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		WebElement table=driver.findElement(By.xpath("//table[@id='myTable']"));
		List<WebElement> trows=table.findElements(By.tagName("tr"));
		
		for (WebElement rows : trows) {
			
			
			String rowtext=rows.getText();
			
			
			if (rowtext.contains("Sarah Lee") && rowtext.contains("Database Administrator")) {
				
				WebElement checkbox=rows.findElement(By.xpath(".//input[@type='checkbox']"));
				
				JavascriptExecutor js= (JavascriptExecutor)driver;
				js.executeScript("arguments[0].scrollIntoView(true);", checkbox);
				if (!checkbox.isSelected()) {
				
					checkbox.click();
					System.out.println("check box is selected ");
				} else {
					System.out.println("checkbox is already selected");

				}
				break;
			} 
		}	
		
	
			
	}

}
