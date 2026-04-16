package com.qspider.learning.testNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ParameterXML {
	
	
	@Test
	public void facebook() throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com/");
		
		
		driver.findElement(By.xpath("//span[text()='Create new account']")).click();
		
		Thread.sleep(3000);
		driver.quit();
	}

}
