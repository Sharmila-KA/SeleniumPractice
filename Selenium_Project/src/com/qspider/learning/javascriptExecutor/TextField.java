package com.qspider.learning.javascriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TextField {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		js.executeScript("window.scrollTo(0,400)");
		
	    driver.findElement(By.id("hide-textbox")).click();	
		WebElement text = driver.findElement(By.id("displayed-text"));
		js.executeScript("arguments[0].value='hello';",text);
		driver.findElement(By.id("show-textbox")).click();
		
	
		
		
		Thread.sleep(2000);
		driver.quit();
	}

}
