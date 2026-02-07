package com.Coforge.AutomationTestPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class MavenTestAutomation {
	WebDriver driver;
	String ChromeBaseUrl = "https://opensource-demo.orangehrmlive.com/";
	String FireFoxBaseUrl = "https://www.opencart.com/";
	String EdgeBaseUrl = "http://www.bing.com/";
	String ChromeBaseUrl1 = "https://www.freecrm.com/";

	@Test(priority = 3)
	public void ChromeTest() {
		driver = new ChromeDriver();
		driver.get(ChromeBaseUrl);
		driver.manage().window().maximize();

		String expectedTitle = "OrangeHRM";
		String actualTitle = driver.getTitle();
		String url = driver.getCurrentUrl();
		int urlLength = url.length();

		System.out.println("Current url:" + url);
		System.out.println("Url Length:" + urlLength);
		System.out.println("Title:" + actualTitle);

		if (actualTitle.equals(expectedTitle)) {
			System.out.println("Title matched: Test script passed: did a wonderful job......!");

		} else {
			System.out.println("wrong URL");
		}
		String actualUrl = url;
		String expectedUrl = driver.getCurrentUrl();

		if (actualUrl.equals(expectedUrl)) {
			System.out.println("Url matched : Test script passed : did a wonderful job");
		} else {
			System.out.println("Url not matched : Test script failed : did job");
		}
		driver.quit();

	}

	@Test(priority = 2)
	public void EdgeDriverTest() {
		driver = new EdgeDriver();
		driver.get(EdgeBaseUrl);
		driver.manage().window().maximize();

		String expectedTitle = "Search - Microsoft Bing";
		String actualTitle = driver.getTitle();
		String url = driver.getCurrentUrl();
		int urlLength = url.length();

		System.out.println("Current url:" + url);
		System.out.println("Url Length:" + urlLength);
		System.out.println("Title:" + actualTitle);

		if (actualTitle.equals(expectedTitle)) {
			System.out.println("Title matched: Test script passed: did a wonderful job......!");

		} else {
			System.out.println("wrong URL");
		}
		String actualUrl = url;
		String expectedUrl = driver.getCurrentUrl();

		if (actualUrl.equals(expectedUrl)) {
			System.out.println("Url matched : Test script passed : did a wonderful job");
		} else {
			System.out.println("Url not matched : Test script failed : did job");
		}
		driver.quit();
	}

	@Test(priority = 1)
	public void firefoxTest() {
		driver = new FirefoxDriver();
		driver.get(FireFoxBaseUrl);
		driver.manage().window().maximize();

		String expectedTitle = "OpenCart - Open Source Shopping Cart Solution";
		String actualTitle = driver.getTitle();
		String url = driver.getCurrentUrl();
		int urlLength = url.length();

		System.out.println("Current url:" + url);
		System.out.println("Url Length:" + urlLength);
		System.out.println("Title:" + actualTitle);

		String actualUrl = url;
		String expectedUrl = driver.getCurrentUrl();
		
		if (actualTitle.equals(expectedTitle)) {
			System.out.println("Title matched: Test script passed: did a wonderful job......!");

		} else {
			System.out.println("wrong URL");
		}
		

		if (actualUrl.equals(expectedUrl)) {
			System.out.println("Url matched : Test script passed : did a wonderful job");
		} else {
			System.out.println("Url not matched : Test script failed : did job");
		}
		driver.quit();
	}

	@Test(priority = 0)
	public void ChromeTest1() {
		driver = new ChromeDriver();
		driver.get(ChromeBaseUrl1);
		driver.manage().window().maximize();

		String expectedTitle = "#1 Free CRM Business Software - Free Forever";
		String actualTitle = driver.getTitle();
		String url = driver.getCurrentUrl();
		int urlLength = url.length();

		System.out.println("Current url:" + url);
		System.out.println("Url Length:" + urlLength);
		System.out.println("Title:" + actualTitle);

		String actualUrl = url;
		String expectedUrl = driver.getCurrentUrl();
		
		if (actualTitle.equals(expectedTitle)) {
			System.out.println("Title matched: Test script passed: did a wonderful job......!");

		} else {
			System.out.println("wrong URL");
		}

		if (actualUrl.equals(expectedUrl)) {
			System.out.println("Url matched : Test script passed : did a wonderful job");
		} else {
			System.out.println("Url not matched : Test script failed : did job");
		}
		driver.quit();

	}

}
