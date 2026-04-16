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
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BBQNation {


	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.barbequenation.com/");
		Thread.sleep(4000);
		driver.findElement(By.xpath("(//*[name()='svg'])[6]")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		WebElement ele = driver.findElement(By.xpath("//input[@placeholder='Search...']"));
		wait.until(ExpectedConditions.visibilityOf(ele)).sendKeys("velachery");
		
		
		WebElement list = driver.findElement(By.xpath("//li[1]/ul/li"));
		wait.until(ExpectedConditions.visibilityOf(list)).click();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0,500);");
		
		driver.findElement(By.xpath("(//span[text()='Reserve Table'])[3]")).click();
		driver.findElement(By.xpath("(//ul[contains(@class,'grid ')])[5]/li[2]")).click();
		driver.findElement(By.xpath("//span[text()='Lunch']")).click();
		driver.findElement(By.xpath("(//ul[contains(@class,'grid ')])[6]/li[3]")).click();
		driver.findElement(By.id("reservation-add-guest-1")).click();
		js.executeScript("window.scrollTo(0,100);");
		driver.findElement(By.id("reservation-add-guest-2")).click();
		js.executeScript("window.scrollTo(0,100);");
		driver.findElement(By.id("reservation-add-guest-3")).click();
		driver.findElement(By.id("reserve-table-btn")).click();
		
		Thread.sleep(3000);
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest= new File("./Screenshots/reservation.png");
		FileHandler.copy(temp, dest);
		
		
		Thread.sleep(3000);
		driver.quit();
		
		
	}

}
