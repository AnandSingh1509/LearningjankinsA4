package com.Ecommerce.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddCart extends BaseClass{
	
	public AddCart(WebDriver driver) {
		super(driver);
		}
    
     @FindBy(xpath = "//span[text()='Shopping cart']")
     private WebElement ShoppingButton;
     
     public void automateAddToCart() {
    	 ShoppingButton.click();
		
	}
		
	}


