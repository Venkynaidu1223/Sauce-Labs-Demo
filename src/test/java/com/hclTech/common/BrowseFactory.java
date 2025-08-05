package com.hclTech.common;

import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class BrowseFactory {
	public WebDriver driver;

	@Test
	public void launchBrowser() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter browser name (chrome/edge): ");
		String browser = sc.nextLine();
		if (browser.equalsIgnoreCase("chrome")) {
			System.setProperty("webdriver.chrome.driver",
					"C:\\Users\\sankarasetty.venka\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("edge")) {
			System.setProperty("webdriver.edge.driver",
					"C:\\Users\\sankarasetty.venka\\Downloads\\edgedriver_win64\\msedgedriver.exe");
			driver = new EdgeDriver();
		} else {
			System.out.println("Invalid browser name.");
			sc.close();
			return;
		}
		driver.get("https://www.google.com");
		System.out.println("Title: " + driver.getTitle());
		sc.close();
	}
}
