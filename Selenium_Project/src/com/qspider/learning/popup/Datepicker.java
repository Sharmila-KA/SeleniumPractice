package com.qspider.learning.popup;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Datepicker {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://jqueryui.com/datepicker/");
		
		driver.switchTo().frame(0);
		driver.findElement(By.id("datepicker")).sendKeys("08/09/2001");
//		driver.findElement(By.id("datepicker")).click();
//		
//		
//		driver.findElement(By.xpath("//a[text()='29']")).click();
		
		
		
		Thread.sleep(2000);
		driver.quit();
		
		
		
		
		
	}

}
