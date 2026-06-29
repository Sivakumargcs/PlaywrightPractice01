package com.Test;

import com.Base.BaseClass;
import com.microsoft.playwright.Page;
import com.pageobjectmodel.LoginPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class LoginTest extends BaseClass {
	
	
	public static void main(String[] args) {
		
		LoginTest test=new LoginTest();
		
		test.page= test.browesrLaunch();
		
		LoginPage lp = new LoginPage(test.page);
		
		lp.navigate();
		lp.loginfunction("student", "Password123");
	
		assertThat(test.page.locator(".post-title")).hasText("Logged In Successfully");
		System.out.println("Assertion Passed");
		
		test.closeBrowser();
	}

}
