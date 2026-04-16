package com.qspider.learning.webdriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigate {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.whatsapp.com/");
		Thread.sleep(300);
		driver.navigate().to("https://www.facebook.com/");
		Thread.sleep(300);
		driver.navigate().back();
		Thread.sleep(300);
		driver.navigate().forward();
		Thread.sleep(300);
		driver.navigate().refresh();
		Thread.sleep(3000);
		driver.quit();
	}

}
