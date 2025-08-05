package com.hclTech.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Login {
	WebDriver driver;

	// Constructor to initialize WebDriver
	public Login(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(name = "user-name")
	WebElement userName;

	@FindBy(id = "password")
	WebElement Password;

	@FindBy(id = "login-button")
	WebElement loginButton;

	public void enterUserName(String username) {
		if (userName.isDisplayed()) {
			userName.sendKeys(username);
		}
	}

	public void enterPassword(String password) {
		if (Password.isDisplayed()) {
			Password.sendKeys(password);
		}
	}

	public void clickLoginButton() {
		loginButton.click();
	}

	public void close() {
		if (driver != null) {
			driver.close(); // Closes the current browser window
		}
	}

	public void quit() {
		if (driver != null) {
			driver.quit(); // Quits the entire browser session
		}
	}
}
