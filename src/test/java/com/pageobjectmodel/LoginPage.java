package com.pageobjectmodel;

import com.microsoft.playwright.Page;

public class LoginPage {
	
	private Page page;
	
	
	public LoginPage(Page page) {
		this.page = page;
	}
	
	private String userName="#username";
	private String passWord="#password";
	private String loginButton="#submit";
	
	public void navigate() {
		page.navigate("https://practicetestautomation.com/practice-test-login/");

	}
	
	public void loginfunction(String Uservalue, String passValue) {
		page.locator(userName).fill(Uservalue);
		page.locator(passWord).fill(passValue);
		page.click(loginButton);
		
	}
	
	

}
