package com.qspider.learning.task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Zomato {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.zomato.com/");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement ele = driver.findElement(By.xpath("//span[text()='CHANGING LIFESTYLES']"));
		js.executeScript("arguments[0].scrollIntoView(true);", ele);
		
		WebElement rest = driver.findElement(By.xpath("//a[@href='https://www.zomato.com/restaurants']"));
		js.executeScript("arguments[0].click();", rest);
		
		WebElement element = driver.findElement(By.xpath("//h1[contains(text(),'Restaurants')]"));
		js.executeScript("arguments[0].scrollIntoView(true);", element);
		
		WebElement card = driver.findElement(By.xpath("(//div[contains(@class,'sc-evWYkj cRThYq')])[1]"));
		js.executeScript("arguments[0].click();", card);
		
		driver.findElement(By.xpath("(//span[text()='Book a table'])[1]")).click();
		
		
		
		
		Thread.sleep(2000);
		driver.quit();
	}

}
