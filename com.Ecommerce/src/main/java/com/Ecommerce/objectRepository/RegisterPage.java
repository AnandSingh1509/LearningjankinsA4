package com.Ecommerce.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BaseClass{
	public RegisterPage(WebDriver driver) {
		super(driver);
		
	}
     @FindBy(id = "gender-male")
     private WebElement maleRadioButton;
     
     @FindBy(id="gender-female")
     private WebElement femaleRadioButton;
     
     @FindBy(id="FirstName")
     private WebElement firtstNameTextField;
     
     @FindBy(id="LastName")
     private WebElement lastNameTextField;
     
     @FindBy(id="Email")
     private WebElement emailTextField;
     
     @FindBy(id="Password")
     private WebElement passwordTextField;
     
     @FindBy(id="ConfirmPassword")
     private WebElement confirmPasswordTextField;
     
     @FindBy(id="register-button")
     private WebElement registerButton;
     
     @FindBy(linkText="Log out")
     private WebElement logoutLink;
     
     public void automateRegisterFunctionality(String firstNAme,String lastName,String email,String password) {
    	 maleRadioButton.click();
    	 firtstNameTextField.sendKeys(firstNAme);
    	 lastNameTextField.sendKeys(lastName);
    	 emailTextField.sendKeys(email);
    	 passwordTextField.sendKeys(password);
    	 confirmPasswordTextField.sendKeys(password);
    	 registerButton.click();
    	 logoutLink.click();
    	 
	}
}
