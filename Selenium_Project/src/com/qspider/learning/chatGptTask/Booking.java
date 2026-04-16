package com.qspider.learning.chatGptTask;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Booking {


	@Test
	public void book() throws IOException, InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.booking.com/");
		Actions act = new Actions(driver);
		closePopup(driver);
		String id = driver.getWindowHandle();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(
        	    ExpectedConditions.visibilityOfElementLocated(By.name("ss"))
        	);
        	act.scrollToElement(element).perform();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("ss"))).sendKeys("Mumbai");
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-testid='searchbox-dates-container']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[text()='10'])[1]"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[text()='15'])[1]"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-testid='occupancy-config']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@aria-hidden='true'])[3]"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@aria-hidden='true'])[3]"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Search']"))).click();
		
	    WebElement star = driver.findElement(By.xpath("//div[text()='4 stars']/ancestor::label"));
	    act.scrollToElement(star).perform();
		WebElement starFilter = wait.until(
			    ExpectedConditions.elementToBeClickable(
			       star
			    )
			);
           
			starFilter.click();
		WebElement av = driver.findElement(By.xpath("(//a[@data-testid='availability-cta-btn'])[1]"));
		act.scrollToElement(av).perform();
		wait.until(ExpectedConditions.elementToBeClickable(av)).click();
		
	
		Set<String> allWindows = driver.getWindowHandles();
        allWindows.remove(id);
		for(String win : allWindows) {
		    driver.switchTo().window(win);
		}
		driver.findElement(By.xpath("(//span[contains(text(),'Reserve')])[1]")).click();
		
		Select select = new Select(driver.findElement(
			    By.xpath("(//select[@data-testid='select-room-trigger'])[1]")
			));

		select.selectByIndex(1);  // only if available
		driver.findElement(By.xpath("(//button[@data-bui-component='Popover'])")).click();
		Thread.sleep(2000);
		screenshot(driver);
		driver.quit();

	}
	public void closePopup(WebDriver driver)
	{
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    
	    try {
	        WebElement popup = wait.until(
	            ExpectedConditions.elementToBeClickable(
	                By.xpath("//*[@aria-label='Dismiss sign-in info.']")
	            )
	        );
	        popup.click();
	    } catch (Exception e) {
	        System.out.println("Popup not appeared");
	    }
	}
	public void screenshot(WebDriver driver) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshots/book.png");
		FileHandler.copy(temp, dest);
	}
}
