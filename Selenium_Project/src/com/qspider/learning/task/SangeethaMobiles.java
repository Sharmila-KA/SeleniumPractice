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

public class SangeethaMobiles {
	
	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.sangeethamobiles.com/");
		
		
		driver.findElement(By.xpath("//button[@class='btn-close']")).click();
		driver.findElement(By.xpath("//input[contains(@class,'search__home')]")).sendKeys("samsung"+Keys.ENTER);
		driver.findElement(By.xpath("(//div[@class=\"product-details\"])[1]//a")).click();
		driver.findElement(By.xpath("//span[text()='Add to Cart']")).click();
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshots/Mobile.png");
		FileHandler.copy(temp, dest);
		
		Thread.sleep(3000);
		driver.quit();
		
	}

}
