package com.qspider.learning.Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Id {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/register");
		
		WebElement fn = driver.findElement(By.id("FirstName"));
		fn.sendKeys("Sharmila");
		Thread.sleep(2000);
		driver.quit();
	}

}
