package com.Ecommerce.Register;



import org.testng.annotations.Test;

import com.Ecommerce.genericUtility.BaseTest;
import com.Ecommerce.objectRepository.LandingPage;
import com.Ecommerce.objectRepository.RegisterPage;

public class RegisterTest2 extends BaseTest {
	
	@Test
	
	public void registerFunctionality() {
		
		LandingPage lp= new LandingPage(driver);
		lp.getRegisterLink().click();
		RegisterPage rp=new RegisterPage(driver);
		rp.automateRegisterFunctionality("Anand","Singh","Anand1509@gmail.com","Anand@123");
		
	}
	

}
