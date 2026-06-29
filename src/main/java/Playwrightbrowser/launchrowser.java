package Playwrightbrowser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;

import com.google.gson.JsonObject;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import org.json.JSONObject;


public class launchrowser {

	public static void main(String[] args) throws IOException {
		
				
		Playwright playwright=Playwright.create();
		Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setArgs(Arrays.asList("--start-maximized")));
		BrowserContext context=browser.newContext(new Browser.NewContextOptions().setViewportSize(null));
				Page page=context.newPage();
		
		page.navigate("https://practicetestautomation.com/practice-test-login/");
		
		page.locator("#username").fill("student");
		page.locator("#password").fill("Password123");
		page.locator("#submit").click();
		
		assertThat(page.locator(".post-title")).hasText("Logged In Successfully");
		System.out.println("Assertion passed");
		
		page.getByText("Log out").click();
		assertThat(page.getByText("Test login")).hasText("Test login");
		System.out.println("Assertion passed");
		
		page.getByText("Contact").click();
		
		String imageUrl = page.locator(".wp-image-91").getAttribute("src");
		
		System.out.println(imageUrl);
		
		APIRequestContext request=playwright.request().newContext();
		APIResponse response= request.get(imageUrl);
		
		Files.write(Paths.get("image.png"),response.body());
		
		System.out.println("Downloaded successfully");
		
		page.locator(".custom-logo").screenshot(new Locator.ScreenshotOptions().setPath(Paths.get("logo.png")));
		
		page.screenshot(new Page.ScreenshotOptions().setFullPage(true).setPath(Paths.get("full.png")));
		
		Locator privacy = page.getByText("Privacy Policy");
		privacy.scrollIntoViewIfNeeded();
		privacy.click();
		
		Page newPage= context.waitForPage(()->{page.click("#menu-item-19");});
				
		APIRequestContext request1=playwright.request().newContext();
		APIResponse response1 =request1.get("url");
		
		String responseText= response1.text();
		
        JSONObject json = new JSONObject(responseText);
        String apiName= json.getJSONObject("data").getString("name");
        
        String uiName= page.locator("headertext").textContent();
        
        if(apiName.equals(uiName)) {
        	System.out.println("Validation passed");
        }else{
        	System.out.println("Validation failed");
        }
		
		
		
	}

}
