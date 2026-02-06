package com.Ecommerce.genericUtility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class CustomListener implements ITestListener{
	
	@Override
	public void onTestFailure(ITestResult result) {
		String name = result.getMethod().getMethodName();
		String time = WebDriversUtility.getCurrentDataTime();
		String screenShotName = name+time;
		
		TakesScreenshot t=(TakesScreenshot) BaseTest.sdriver;
		File src=t.getScreenshotAs(OutputType.FILE);
		File dst=new File("./src/test/resources/FailedScreenShot/"+screenShotName+".png");
		try {
			FileHandler.copy(src,dst);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
