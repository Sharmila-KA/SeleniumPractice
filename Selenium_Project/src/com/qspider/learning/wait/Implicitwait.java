package com.qspider.learning.wait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Implicitwait {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));// it works only for findelement and findelements
		
		driver.findElement(By.id("name")).sendKeys("twinkie");
		
		driver.get("https://www.flipkart.com");
		driver.findElement(By.xpath("//span[@role='button']")).click();
		driver.findElement(By.name("q")).sendKeys("macbook"+Keys.ENTER);
		
		Thread.sleep(3000);
		driver.quit();
		
	}

}
