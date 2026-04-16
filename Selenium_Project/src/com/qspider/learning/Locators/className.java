package com.qspider.learning.Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class className {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com");
		driver.findElement(By.className("ico-login")).click();
		driver.get("https://www.amazon.in");
//		driver.findElement(By.className("nav-input nav-progressive-attribute")).sendKeys("iphone");
		driver.findElement(By.className("nav-input")).sendKeys("iphone");
		
		
        
		Thread.sleep(2000);
		driver.quit();
	}

}
