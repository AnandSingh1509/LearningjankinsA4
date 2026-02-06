package com.Ecommerce.genericUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.beust.jcommander.Parameter;

public class BaseTest implements IAutoConstant 
{
	public FileUtility f = new FileUtility();
	public WebDriversUtility w= new WebDriversUtility();
	public ExcelUtility e=new ExcelUtility();
	public WebDriver driver;
	public static WebDriver sdriver;
	
	@Parameters("browser")
	
	
	@BeforeClass(alwaysRun = true)
	public void setUp(@Optional("chrome") String browser)throws IOException
	{
		//String browser =f.readProperty(PROPPATH,"browser");
		String url =f.readProperty(PROPPATH,"url");
		switch (browser) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		default:
		      Reporter.log("Invalid browser");
		}
		sdriver=driver;
		w.maximize(driver);
		w.implicitWait(driver,TIMESECONDS);
		w.launchApplication(driver,url);
	}
	@AfterClass(alwaysRun = true)
	public void teardown()
	{
		driver.quit();
	}
}