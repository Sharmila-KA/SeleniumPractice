package com.qspider.learning.webdriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetPageSource {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://web.whatsapp.com/");
		System.out.println(driver.getPageSource());
	}

}
