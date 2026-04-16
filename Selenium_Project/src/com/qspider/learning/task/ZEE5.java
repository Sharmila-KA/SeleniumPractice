package com.qspider.learning.task;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ZEE5 {
	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.zee5.com/");
		
		driver.findElement(By.id("searchInput")).sendKeys("The kerala story"+Keys.ENTER);
		
		driver.findElement(By.xpath("//img[@alt='The Kerala Story Movie']")).click();
		//before
//		driver.findElement(By.xpath("//button[@title='Quality selector']")).click();
		Thread.sleep(6000);
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp=ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshots/before.png");
		FileHandler.copy(temp, dest);
		driver.findElement(By.xpath("//button[@title='Quality selector']")).click();
		driver.findElement(By.xpath("//span[text()='SD - 576p']")).click();
		
		File tempafter=ts.getScreenshotAs(OutputType.FILE);
		File destafter = new File("./Screenshots/after.png");
		FileHandler.copy(tempafter, destafter);
		
		Thread.sleep(3000);
		driver.quit();
	}

}
