package com.qspider.learning.webdriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetCurrentUrl {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://web.whatsapp.com/");
		System.out.println(driver.getTitle());
		Thread.sleep(3000);
		System.out.println(driver.getCurrentUrl());
	}

}
