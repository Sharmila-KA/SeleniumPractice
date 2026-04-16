package com.qspider.learning.iframe;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframes {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
		
		//default
		Thread.sleep(3000);
		driver.switchTo().frame(0);
		driver.findElement(By.id("username")).sendKeys("Qspider");
		driver.switchTo().parentFrame();
		driver.findElement(By.partialLinkText("Nested iframe")).click();
		//nested
		Thread.sleep(3000);
		driver.switchTo().frame(0).switchTo().frame(0);
		driver.findElement(By.id("email")).sendKeys("abc@gmail.com");
		driver.switchTo().defaultContent();
		driver.findElement(By.xpath("//section[text()='Web Elements']")).click();
		
		//multiple
		driver.get("https://demoapps.qspiders.com/ui/frames/multiple?sublist=2");
		Thread.sleep(2000);
		driver.switchTo().frame(0);
		driver.findElement(By.id("email")).sendKeys("abc@gmail.com");
		driver.switchTo().parentFrame().switchTo().frame(1);
		driver.findElement(By.id("username")).sendKeys("Abc");
		
		
		Thread.sleep(3000);
		driver.quit();
		
	}

}
