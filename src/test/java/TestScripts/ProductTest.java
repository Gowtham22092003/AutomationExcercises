package TestScripts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import GenricPackage.BaseClass;

public class ProductTest extends BaseClass{
	
	
	@Test(priority=1 , groups="regression")
	public void ProductTest() {
		
		test=extent.createTest("Product Test");
		
		driver.findElement(By.xpath("//input[@id='search_product']")).sendKeys("top");
		
		driver.findElement(By.xpath("//button[@id='submit_search']")).click();
		
		List< WebElement >productNames=driver.findElements(By.xpath("//div[@class='features_items']"));
		 
		List<String> productList=new ArrayList<String>();
		
		System.out.println("\n Product List Name");
		for (int i = 0; i < Math.min(5, productNames.size()); i++) {
			
			String Name=productNames.get(i).getText();	
			productList.add(Name);
			System.out.println((i+1)+ ","+Name);
     	}
		
		List <WebElement> CategoryElements=driver.findElements(By.xpath("//div[@id='accordian']"));
		Set<String> uniqueCategories=new HashSet<String>();
		for (WebElement category : CategoryElements) {
			
			uniqueCategories.add(category.getText().trim());
			
		}
		
		System.out.println("Unique Catgory ");
		for (String cat : uniqueCategories) {
			
			System.out.println(cat);
		}
		
		
		List  <	WebElement >productprices =driver.findElements(By.xpath("//div[@class='productinfo text-center']/h2"));
		
		Map<String, String> productpriceMap=new HashMap<>();
		System.out.println("ProductName and Price using MAP");
		for (int i = 0; i < Math.min(5, productNames.size()); i++) {
			
		String	Names=productNames.get(i).getText();
		String price=productprices.get(i).getText();
		
		productpriceMap.put(Names, price);
		System.out.println(Names +" --> "+price);
		
		
		test.pass("ProductTest is Sucessfull");
			
		}
		
	}

}
