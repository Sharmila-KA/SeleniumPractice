package com.qspider.learning.Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Name {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/register");
		
//		driver.findElement(By.name("Gender")).click();
		List<WebElement> gen = driver.findElements(By.name("Gender"));
		gen.get(1).click();
		System.out.println(gen.size());
		
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.name("q")).sendKeys("samsung"+Keys.ENTER);
		Thread.sleep(2000);
		driver.quit();
	}

}
