package TestScripts;

import org.testng.Assert;
import org.testng.ITestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import GenricPackage.BaseClass;

@Listeners(GenricPackage.testListner.class)
public class LoginTest  extends BaseClass{
	
	
	
	@Test
	public void loginTest() {
		
		Assert.assertTrue(false);
		
		
	}

}
