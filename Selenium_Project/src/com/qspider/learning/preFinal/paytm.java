package com.qspider.learning.preFinal;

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
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class paytm {
	
	@Test
	public void polo() throws InterruptedException, IOException {

	    WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    Actions act = new Actions(driver);

	    driver.get("https://paytm.com/");
	    String parentId = driver.getWindowHandle();

	    // Hover and click Flights
	    WebElement ticket = driver.findElement(By.xpath("//li[text()='Ticket Booking']"));
	    act.moveToElement(ticket).perform();
	    driver.findElement(By.xpath("//a[text()='Flight Tickets']")).click();

	    wait.until(ExpectedConditions.numberOfWindowsToBe(2));

	    // Switch to child window
	    for (String id : driver.getWindowHandles()) {
	        if (!id.equals(parentId)) {
	            driver.switchTo().window(id);
	        }
	    }

	    // Source city
	    wait.until(ExpectedConditions.elementToBeClickable(By.id("srcCode"))).click();
	    WebElement inputBox = driver.findElement(By.id("text-box"));
	    inputBox.sendKeys("Chennai");

	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//div[contains(text(),'Chennai')]"))).click();

	    driver.findElement(By.id("destCode")).click();
	    WebElement inputBox2 = driver.findElement(By.id("text-box"));
	    inputBox2.clear();
	    inputBox2.sendKeys("Bengaluru");

	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//*[@id=\"popularCityName\"]/div[2]/div[1]"))).click();
	    
	    driver.findElement(By.xpath("//div[text()='Search Flights']")).click();
	    
	    driver.findElement(By.xpath("(//button[text()='View Fare'])[1]")).click();
	    driver.findElement(By.xpath("(//button[text()='Proceed'])")).click();
	    
	    Set<String> secId = driver.getWindowHandles();
	    secId.remove(parentId);
	    for (String string : secId) {
			while(true)
			{
				driver.switchTo().window(string);
				Thread.sleep(2000);
				if (driver.getTitle().contains("Flight")) {
					break;
				}
				
			}
		}
	    

	   
	    screenshot(driver, "flight.png");
	    Thread.sleep(2000);
	    driver.quit();
	}
	public void screenshot(WebDriver driver,String name) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshots/"+name);
		FileHandler.copy(temp, dest);
	}

}
