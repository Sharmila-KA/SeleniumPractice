package com.qspider.learning.testNG;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ThreadPoolSize {
	
	
	@Test(invocationCount = 3,threadPoolSize = 3)
	public void parallel() throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.whatsapp.com/");
		
		System.out.println(driver.getTitle());
		
		Thread.sleep(3000);
		driver.quit();
	     
	     
	}

}
