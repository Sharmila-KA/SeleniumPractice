package com.qspider.learning.javascriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scroll {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.oracle.com/database/technologies/oracle-database-software-downloads.html");
		
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("window.scrollBy(0,500);");
//		Thread.sleep(2000);
//		js.executeScript("window.scrollBy(0,1000);");
//		js.executeScript("window.scrollBy(0,1500);");
		
//		Thread.sleep(2000);
//		js.executeScript("window.scrollTo(0,500);");
//		Thread.sleep(2000);
//		js.executeScript("window.scrollTo(0,1000);");
		js.executeScript("window.scrollTo(0,document.body.scrollHeight);");//for page down
		Thread.sleep(2000);
		js.executeScript("window.scrollTo(0,0);");// for page up
		
		
		
		
//		WebElement ele = driver.findElement(By.id("db_ee"));
		
//		js.executeScript("arguments[0].scrollIntoView(true);", ele);
//		js.executeScript("arguments[0].scrollIntoView(false);", ele);
		
		
		Thread.sleep(2000);
		driver.quit();
	}

}
