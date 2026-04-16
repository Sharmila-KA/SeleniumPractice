package com.qspider.learning.Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByContains {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		driver.findElement(By.xpath("//span[contains(text(),'Forgotten password?')]")).click();

		
		driver.get("https://www.flipkart.com");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//span[@role='button']")).click();
		driver.findElement(By.xpath("(//input[contains(@name,'q')])[1]")).sendKeys("samsung"+Keys.ENTER);
		
		Thread.sleep(2000);
		driver.quit();
	}

}
