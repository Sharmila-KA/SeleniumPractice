package com.qspider.learning.wait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name"))).sendKeys("hello");
		
		driver.get("https://www.google.com/maps");
		
		wait.until(ExpectedConditions.titleContains("Google Maps"));
		driver.findElement(By.name("q")).sendKeys("coimbatore"+Keys.ENTER);
		
		wait.until(ExpectedConditions.urlContains("Coimbatore"));
		driver.findElement(By.xpath("//div[text()='Directions']")).click();
		
		
		
		
		Thread.sleep(5000);
		driver.quit();
		
	}
	

}
