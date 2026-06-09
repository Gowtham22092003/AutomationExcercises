package TestScripts;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonProduct {
	public static void main(String[] args) {
		
	
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.amazon.in/");
		
		
		JavascriptExecutor js= (JavascriptExecutor)driver;
		
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		
		WebElement aboutAmazon=driver.findElement(By.xpath("//a[.='About Amazon']"));
		
		aboutAmazon.click();
		
		
		
//		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Iphone 16 pro max");
//		
//		driver.findElement(By.id("nav-search-submit-button")).click(); // search icon 
//		
//		driver.findElement(By.xpath("(//div[@class='a-section a-spacing-small a-spacing-top-small'])[5]")).click();
//		
//		Set<String> childwindow=driver.getWindowHandles();
//		
//		for (String child : childwindow) {
//			
//			driver.switchTo().window(child);
//			
//			String	title=driver.getTitle();
//			
//			if (title.contains("https://www.amazon.in/Apple-iPhone-15-128-GB/dp/B0CHX3TW6X/ref=sr_1_2_sspa?dib=eyJ2IjoiMSJ9.4Eri6YFDqFLi__7elYEh4OjztCrHl2UiBQx5hSRI")) {
//				
//				break;
//			}
//		}
//		
//	
   }

}
