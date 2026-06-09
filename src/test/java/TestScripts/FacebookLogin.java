package TestScripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookLogin {

	public static void main(String[] args) {

		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.instagram.com/accounts/login/?hl=en");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("gautham");
		driver.findElement(By.xpath("//input[@name='pass']")).sendKeys("12334567");
		driver.findElement(By.xpath("(//span[.='Log in'])[1]")).click();

		WebElement errormsg=driver.findElement(By.xpath("//a[.='Find your account and log in.']"));
		
		String errortxt=errormsg.getText();
		if (errortxt.contains("Find your account and log in")) {
			
			System.out.println("Login is Failed");
			
		} else {
			System.out.println("Login is succes");
		}
	}

}
