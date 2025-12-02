package Test;

import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.LoginPage;
import base.BaseClass;


public class LoginTest extends BaseClass {
	
	@Test
	public void testLoginPage() {
	LoginPage page = new LoginPage(driver);
	page.UserName("admin@yourstore.com");
	page.Password("admin");
	page.ButtonClick();
	
	System.out.println("\nGet Current URL");
	System.out.println(driver.getCurrentUrl());
	System.out.println("\nGet The URL Title\n");
	System.out.println(driver.getTitle());
	Assert.assertEquals( driver.getTitle(),"Just a moment...");
	System.out.println("\nget the page source\n");
	System.out.println(driver.getPageSource());
	

}
}
