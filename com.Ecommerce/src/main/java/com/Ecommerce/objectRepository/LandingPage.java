package com.Ecommerce.objectRepository;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LandingPage extends BaseClass {

	public LandingPage(WebDriver driver) {
		super(driver);

	}

	@FindBy(linkText = "Register")
	private WebElement registerLink;

	public WebElement getRegisterLink() {
		return registerLink;
	}

	@FindBy(xpath = "//a[@class='ico-login']")
	private WebElement loginLink;

	public WebElement getLoginLink() {
		return loginLink;
	}
	
	@FindBy(xpath = "//a[text()='14.1-inch Laptop']/ancestor::div[@class='item-box']/descendant::input[@value='Add to cart']")
	private WebElement AddtoCart;

	public WebElement getAddtoCart() {
		return AddtoCart;
	}

	

	

}
