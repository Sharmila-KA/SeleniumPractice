package com.qspider.learning.testNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput.ScrollOrigin;
import org.testng.annotations.Test;

public class Demo {
		
	@Test(priority=3,invocationCount = 2,enabled = true,dependsOnMethods = "meta")
	public void amazon() throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.amazon.in/");
		
		
		Thread.sleep(2000);
		driver.quit();
	}
	
	@Test(priority=2,dependsOnMethods = "scroll")
	public void meta() throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com/");
		
		
		Thread.sleep(2000);
		driver.quit();
	}
	
	@Test(priority=1)
	public void scroll() throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		
		Actions act = new Actions(driver);
		
//		act.scrollByAmount(0, 500).perform();
		
		WebElement ele = driver.findElement(By.xpath("//h3[text()='Follow us']"));
		act.scrollToElement(ele).perform();
		
		ScrollOrigin origin = ScrollOrigin.fromElement(ele);
		act.scrollFromOrigin(origin, 0, 200).perform();
		
		
		
		
		Thread.sleep(3000);
		driver.quit();
		
	}

}
