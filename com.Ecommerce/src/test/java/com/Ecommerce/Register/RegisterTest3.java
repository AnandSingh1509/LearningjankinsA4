package com.Ecommerce.Register;



import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Ecommerce.genericUtility.BaseTest;
import com.Ecommerce.objectRepository.LandingPage;
import com.Ecommerce.objectRepository.RegisterPage;

public class RegisterTest3 extends BaseTest {
	
	@DataProvider(name="RegisterData")
	public Object[][] getRegisterData() throws EncryptedDocumentException, IOException{
		return e.getMultipleDataFromExcel(EXCELPATH,REG_SHEET);
		
	}
	
	
	@Test(dataProvider = "RegisterData")
	
	public void registerFunctionality(String firstName,String lastName,String email,String password) {
		
		
		LandingPage lp= new LandingPage(driver);
		lp.getRegisterLink().click();
		RegisterPage rp=new RegisterPage(driver);
		rp.automateRegisterFunctionality(firstName,lastName,email,password);
		
	}
	

}
