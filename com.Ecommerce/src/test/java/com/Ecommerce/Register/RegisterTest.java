package com.Ecommerce.Register;



import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Ecommerce.genericUtility.BaseTest;
import com.Ecommerce.objectRepository.LandingPage;
import com.Ecommerce.objectRepository.RegisterPage;

public class RegisterTest extends BaseTest {
	
	@DataProvider(name="RegisterData")
	public Object[][] getRegisterData(){
		Object [][] data=new Object[3][4];
	    data[0][0] = "Anand";
	    data[0][1] = "Singh";
	    data[0][2] = "Anannd@gmail.com";
	    data[0][3] = "Anand123";
	    
	    data[1][0] = "Lalit";
	    data[1][1] = "kumar";
	    data[1][2] = "lalit@gmail.com";
	    data[1][3] = "lalit123";
	    
	    data[2][0] = "Amit";
	    data[2][1] = "kumar";
	    data[2][2] = "Amit@gmail.com";
	    data[2][3] = "Amit123";
	    
	    return data;
	}
	
	
	@Test(dataProvider = "RegisterData")
	
	public void registerFunctionality(String firstName,String lastName,String email,String password) {
		
		
		LandingPage lp= new LandingPage(driver);
		lp.getRegisterLink().click();
		RegisterPage rp=new RegisterPage(driver);
		rp.automateRegisterFunctionality(firstName,lastName,email,password);
		
	}
	

}
