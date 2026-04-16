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

public class Rare {
      public static void main(String[] args) throws InterruptedException, IOException {
    		WebDriver driver = new ChromeDriver();
    		driver.manage().window().maximize();
    		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    		driver.get("https://thehouseofrare.com/");
    		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    		Actions act = new Actions(driver);
    		
    		WebElement navi = driver.findElement(By.partialLinkText("WOMEN"));
    		act.moveToElement(navi).perform();
    		
    		WebElement cloth = driver.findElement(By.partialLinkText("CLOTHING"));
    		act.moveToElement(cloth).perform();
    		
    		WebElement winter = driver.findElement(By.partialLinkText("WINTER WEAR"));
    		act.moveToElement(winter).click().perform();
    		
    	    JavascriptExecutor js = (JavascriptExecutor) driver;
    	    js.executeScript("window.scrollTo(0,300);");
    		
    		driver.findElement(By.xpath("(//div[@class='product-main-inner'])[1]")).click();
    		
    		WebElement size = driver.findElement(By.xpath("(//span[@class=\"size-title\"])[4]"));
    		wait.until(ExpectedConditions.elementToBeClickable(size));
    		size.click();
    		
//    		WebElement cart = driver.findElement(By.xpath("//button[@name='add']"));
//    		js.executeScript("arguments[0].scrollIntoView(false);",cart);
    		 js.executeScript("window.scrollTo(0,800);");
    	
    		WebElement cartBtn = driver.findElement(By.xpath("//button[@name='add']"));
    		wait.until(ExpectedConditions.visibilityOfAllElements(cartBtn));
    		cartBtn.click();
//    		
//    		WebElement cartIcon = driver.findElement(By.xpath("(//img[@class='header-dark-theme-logo'])[1]"));
//    		wait.until(ExpectedConditions.visibilityOfAllElements(cartIcon));
//    		cartIcon.click();
//    		
    		Thread.sleep(2000);
    		TakesScreenshot ts = (TakesScreenshot) driver;
    		File temp = ts.getScreenshotAs(OutputType.FILE);
    		File dest= new File("./Screenshots/cart.png");
    		FileHandler.copy(temp, dest);
    		    		
    		Thread.sleep(3000);
    		driver.quit();
    		
    		
	}

}
