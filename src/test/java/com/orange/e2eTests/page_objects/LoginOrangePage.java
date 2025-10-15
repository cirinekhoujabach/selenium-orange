package com.orange.e2eTests.page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import com.orange.e2eTests.utils.BasePage;
import com.orange.e2eTests.utils.Setup;

public class LoginOrangePage  extends BasePage{
	
	/*Retrieve element*/
	@FindBy(how = How.XPATH, using = "//input[@placeholder='Username']")
	private static WebElement username;

	@FindBy(how = How.XPATH, using = "//input[@placeholder='Password']")
	private static WebElement password;

	@FindBy(how = How.XPATH, using = "//button[@type='submit']")
	private static WebElement btnLogin;

	//@FindBy(how = How.ID, using = "SoftTyp3")
	//private static WebElement totalTickets;

	public LoginOrangePage() {
		super(Setup.getDriver());
		// TODO Auto-generated constructor stub
	}
	
	public static WebElement getUsername() {
		return username;
	}

	public static WebElement getPassword() {
		return password;
	}
	
	public static WebElement getBtnLogin() {
		return btnLogin;
	}
	


}
