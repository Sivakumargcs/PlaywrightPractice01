package com.Base;

import java.util.Arrays;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BaseClass {
	
	public Playwright playwright;
	public Browser browser;
	public BrowserContext context;
	public Page page;
	
	public Page browesrLaunch() {

		playwright=Playwright.create();
		browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setArgs(Arrays.asList("--start-maximized")));
		context = browser.newContext(new Browser.NewContextOptions().setViewportSize(null));
		page=context.newPage();
		return page;
	}

	 public void closeBrowser() {
		 browser.close();
		 playwright.close();
	}
	
}
