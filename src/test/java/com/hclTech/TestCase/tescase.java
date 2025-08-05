package com.hclTech.TestCase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.hclTech.common.BrowseFactory;
import com.hclTech.elements.Login;

public class tescase {
	WebDriver driver;
	Login loginpage;

	@BeforeMethod
	public void setUp() {
		BrowseFactory bf = new BrowseFactory();
		bf.launchBrowser();
		driver = bf.driver;
		driver.get("https://www.saucedemo.com/");
		loginpage = PageFactory.initElements(driver, Login.class);
	}

	@Test
	public void testLogin() {
		loginpage.enterUserName("standard_user");
		loginpage.enterPassword("secret_sauce");
		loginpage.clickLoginButton();
		loginpage.quit();
	}

	@Test
	public void testLogin1() {
		loginpage.enterUserName("standard_use");
		loginpage.enterPassword("secret_sauce");
		loginpage.clickLoginButton();

	}

}