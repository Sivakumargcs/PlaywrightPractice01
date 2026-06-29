package Playwrightbrowser;

import java.util.Arrays;
import java.util.List;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class frameTest {
	

	public static void main(String[] args) {

		Playwright playwright=Playwright.create();
		Browser browser=playwright.chromium().launch
				(new BrowserType.LaunchOptions()
				.setHeadless(false).setArgs(Arrays.asList("--start-maximized")));
		BrowserContext context=browser.newContext(new Browser.NewContextOptions().setViewportSize(null));
		
		Page page=context.newPage();
		
		page.navigate("https://www.flipkart.com/");
		page.locator(".b3wTlE").click();
		
		page.locator("input[name=\"q\"]:not([readonly])").fill("iphone 15");
		page.locator("input[name=\"q\"]:not([readonly])").press("Enter");
		
		Locator product = page.locator(".RG5Slk");
		
		Page newPage=page.waitForPopup(()->{
			product.first().click();
		});
		
		String price= newPage.locator("div[class=\"v1zwn21l v1zwn20 _1psv1zeb9 _1psv1ze0\"]").textContent();
		System.out.println(price);
		
	}

}
