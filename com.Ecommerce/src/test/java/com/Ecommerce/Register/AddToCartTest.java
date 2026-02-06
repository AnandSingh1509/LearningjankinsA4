package com.Ecommerce.Register;

import org.testng.annotations.Test;

import com.Ecommerce.genericUtility.BaseTest;
import com.Ecommerce.objectRepository.AddCart;
import com.Ecommerce.objectRepository.LandingPage;

public class AddToCartTest extends BaseTest{
	
	@Test
	public void addCartFunctionality() throws InterruptedException {
		LandingPage add=new LandingPage(driver);
		add.getAddtoCart().click();
		AddCart a=new AddCart(driver);
		a.automateAddToCart();
		Thread.sleep(6000);

	}

}
