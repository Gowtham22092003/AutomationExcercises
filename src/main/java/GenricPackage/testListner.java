package GenricPackage;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class testListner extends BaseClass  implements ITestListener{
	
	@Override
	public void onTestFailure(ITestResult result) {
		
		screenShotUtility.captureScreeenshot(driver);
		
		System.out.println("Screenshot capture for failed test");
		
	}
	

}
