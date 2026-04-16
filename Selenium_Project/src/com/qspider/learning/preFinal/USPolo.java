package com.qspider.learning.preFinal;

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
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class USPolo {
	
	@Test
	public void polo() throws InterruptedException, IOException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		Actions act = new Actions(driver);
		driver.get("https://uspoloassn.in/");
		try {
		driver.findElement(By.id("moe-dontallow_button")).click();
		}
		catch (Exception e) {
			System.out.println("No notification found");
		}
		closePopup(driver);
		WebElement men = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[@category='menswear'])[2]")));
		act.moveToElement(men).perform();
		WebElement shirt = driver.findElement(By.xpath("(//a[@href='/collections/men-polo-shirts'])[2]"));
		shirt.click();
		
		WebElement arrival = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[text()='New Arrivals'])[4]")));
		arrival.click();
		wait.until(ExpectedConditions.stalenessOf(arrival));
		
		WebElement sh = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[contains(@class,'st-checkbox')])[3]")));
		sh.click();
//		wait.until(ExpectedConditions.stalenessOf(sh));
		WebElement ele = driver.findElement(By.className("cart-icon-image-popup"));
		act.moveToElement(ele).perform();
		WebElement firstPro = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"searchModal\"]/div/div[1]/div[1]/div[1]/div[2]/div[4]/div/div/div[1]/figure/a/img[1]")));
		firstPro.click();
		wait.until(ExpectedConditions.stalenessOf(firstPro));
		
		act.scrollByAmount(0, 1000).perform();
		WebElement cart = driver.findElement(By.id("addToCart"));
		cart.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.className("go-to-cartBtn"))).click();
		
		
	
		
		Thread.sleep(2000);
		screenshot(driver,"uspolo.png");
		driver.quit();
		
		
		
	}
	
	public void closePopup(WebDriver driver)
	
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("promo-close"))).click();
		
	}
	public void screenshot(WebDriver driver,String name) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshots/"+name);
		FileHandler.copy(temp, dest);
	}

}
