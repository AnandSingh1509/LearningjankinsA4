package com.Ecommerce.genericUtility;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.WebDriver;

public class WebDriversUtility {
	
	public void maximize(WebDriver driver)
	{
		driver.manage().window().maximize();
	}
	public void implicitWait(WebDriver driver,int seconds)
	{
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
	}
    public void launchApplication(WebDriver driver,String url)
    {
	driver.get(url);
    }
    public static String getCurrentDataTime() {
    	LocalDateTime now=LocalDateTime.now();
    	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy_MM_dd_HH_mm_SS");
    	return now.format(formatter);
    	
    	
		
	}
}
