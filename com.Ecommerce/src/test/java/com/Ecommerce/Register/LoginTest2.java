package com.Ecommerce.Register;


import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.Ecommerce.genericUtility.BaseTest;
import com.Ecommerce.genericUtility.CustomListener;
import com.Ecommerce.objectRepository.LandingPage;
import com.Ecommerce.objectRepository.LoginPage;
@Listeners(CustomListener.class)
public class LoginTest2 extends BaseTest {
	
	@DataProvider(name="loginData")
	public Object[][] getLoginData() throws EncryptedDocumentException, IOException{
		return e.getMultipleDataFromExcel(EXCELPATH, LOGINSHEET);
	}

	@Test(dataProvider = "loginData")
	public void automateLogin(String email,String password) {
		
		LandingPage lp= new LandingPage(driver);
		lp.getLoginLink().click();
		
		//hardAssertion
		Assert.assertEquals(driver.getTitle(),"Demo Web Shop. Login","login page is displayed");
		LoginPage lo=new LoginPage(driver);
		lo.automateLoginPage(email,password);
		Assert.assertEquals(lo.getLogoutLink().isDisplayed(),true);
		
		
	}
	

}
