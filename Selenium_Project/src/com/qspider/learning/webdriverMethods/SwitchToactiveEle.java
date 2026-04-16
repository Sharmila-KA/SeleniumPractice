package com.qspider.learning.webdriverMethods;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchToactiveEle {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com/");
		
		
		driver.switchTo().activeElement().sendKeys("ABC"+Keys.TAB+"acb@123");
	
		
		
		Thread.sleep(3000);
		driver.quit();
	}

}
