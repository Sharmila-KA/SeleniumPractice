package com.qspider.learning.TakeScreenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class WebElementSS {
	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//span[@role='button']")).click();
		Thread.sleep(2000);
		WebElement ele = driver.findElement(By.name("q"));
		File temp = ele.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshots/webElementSS.png");
		FileHandler.copy(temp, dest);
		Thread.sleep(2000);
		WebElement logo = driver.findElement(By.xpath("(//div[contains(@class,'grid-formation grid-column-6')])[1]"));
		File temps = logo.getScreenshotAs(OutputType.FILE);
		File dests = new File("./Screenshots/logo.png");
		FileHandler.copy(temps, dests);
	
		
		 
		Thread.sleep(2000);
		driver.quit();
		
	}

}
