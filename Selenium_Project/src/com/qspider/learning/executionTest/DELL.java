package com.qspider.learning.executionTest;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DELL {


	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.dell.com/");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		Actions act = new Actions(driver);
		WebElement ele = driver.findElement(By.xpath("//span[text()='Computers & Accessories']"));
		act.moveToElement(ele).perform();
		
		driver.findElement(By.partialLinkText("Laptops")).click();
	    WebElement move = driver.findElement(By.xpath("//strong[text()='Filter Results']"));
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView(true);",move);
	    Thread.sleep(3000);
	    driver.findElement(By.xpath("//button[@aria-label='Close']")).click();
	    if (driver.findElements(By.xpath("//button[text()='No, thanks']")).size() > 0) {
	        WebElement popupBtn = wait.until(
	            ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='No, thanks']"))
	        );
	        popupBtn.click();
	    }
	    
	    WebElement touch = driver.findElement(By.xpath("//input[@name='amshopby[touch_screen][]']"));
	    wait.until(ExpectedConditions.elementToBeClickable(touch)).click();
	    wait.until(ExpectedConditions.stalenessOf(touch));
	    WebElement storage = driver.findElement(By.xpath("(//input[@name='amshopby[storage_size][]'])[1]"));
	    wait.until(ExpectedConditions.elementToBeClickable(storage)).click();
	    wait.until(ExpectedConditions.stalenessOf(storage));
	    WebElement buy = driver.findElement(By.xpath("(//li[@class='item product product-item'])[1]"));
	    wait.until(ExpectedConditions.elementToBeClickable(buy)).click();

//	    WebElement scroll = driver.findElement(By.xpath("(//span[@data-ui-id='page-title-wrapper'])[2]"));
//	    js.executeScript("arguments[0].scrollIntoView(true);",scroll);
//	    
	    
	    Thread.sleep(5000);
	    if (driver.findElements(By.xpath("//button[text()='No, thanks']")).size() > 0) {
	        WebElement popupBtn = wait.until(
	            ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='No, thanks']"))
	        );
	        popupBtn.click();
	    }
	    
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest= new File("./Screenshots/buy.png");
		FileHandler.copy(temp, dest);
		
		
		Thread.sleep(3000);
		driver.quit();
		
		
	}

}
