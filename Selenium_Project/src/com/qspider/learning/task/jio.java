package com.qspider.learning.task;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput.ScrollOrigin;
import org.openqa.selenium.io.FileHandler;

public class jio {
	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.jio.com/");
		
		driver.findElement(By.id("jds-text")).click();
		driver.findElement(By.xpath("(//div[text()='Prepaid'])[1]")).click();
		
		WebElement ele = driver.findElement(By.xpath("//h2[text()='Choose a data pack as per your needs']"));
		Actions act = new Actions(driver);
		ScrollOrigin org = ScrollOrigin.fromElement(ele);
		act.scrollFromOrigin(org, 0, 500);
		
		
		driver.findElement(By.xpath("//button[@aria-label='Check 1.5 GB/day plans']")).click();
		driver.findElement(By.xpath("//button[@aria-label='Buy ₹889 plan']")).click();
		
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshots/plan.png");
		FileHandler.copy(temp, dest);
		
		
		Thread.sleep(2000);
		driver.quit();
		
	}

}
