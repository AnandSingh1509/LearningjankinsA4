package com.Ecommerce.Register;

import org.testng.annotations.Test;

import com.Ecommerce.genericUtility.BaseTest;
import com.Ecommerce.objectRepository.LandingPage;
import com.Ecommerce.objectRepository.LoginPage;

public class LoginTest extends BaseTest {
	
	

	@Test
	public void loginFunctionality() {
		
		LandingPage lp= new LandingPage(driver);
		lp.getLoginLink().click();
		LoginPage lo=new LoginPage(driver);
		lo.automateLoginPage("Anand1509@gmail.com","Anand@123");
		
		
	}
	

}
