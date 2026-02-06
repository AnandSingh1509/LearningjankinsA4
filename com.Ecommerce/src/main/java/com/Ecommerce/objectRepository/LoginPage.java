package com.Ecommerce.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BaseClass{
	
	public  LoginPage(WebDriver driver) {
		super(driver);
		
	}
	@FindBy(id="Email")
	private WebElement emailTextField;
	
	@FindBy(id="Password")
	private WebElement passwordTextField;
	
	@FindBy(xpath = "//label[text()='Remember me?']")
	private WebElement rememberMeCheckbox;
	
	@FindBy(xpath = "//input[@value='Log in']")
	private WebElement loginButton;
	
	@FindBy(linkText="Log out")
    private WebElement logoutLink;
	
	public void automateLoginPage(String email,String password) {
		emailTextField.sendKeys(email);
		passwordTextField.sendKeys(password);
		rememberMeCheckbox.click();
		loginButton.click();
		logoutLink.click();
			
		
	}

	public WebElement getLogoutLink() {
		// TODO Auto-generated method stub
		return logoutLink;
	}
	
	

}
