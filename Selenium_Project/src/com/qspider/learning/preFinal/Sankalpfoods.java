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
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Sankalpfoods {
	
	@Test
	public void food() throws IOException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		Actions act = new Actions(driver);
		driver.get("https://shop.sankalpfoods.com/");
		WebElement shop = driver.findElement(By.xpath("//a[text()='Shop'][1]"));
		act.moveToElement(shop).perform();
		driver.findElement(By.xpath("//a[text()='Combo Offers'][1]")).click();
		
		driver.findElement(By.xpath("(//a[@class='next page-numbers'])[1]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"main\"]/div[2]/ul/li[1]/div[1]/a/div/div/img")).click();
		
		WebElement cart = driver.findElement(By.name("add-to-cart"));
		act.scrollToElement(cart).perform();
		
		driver.findElement(By.xpath("//span[@aria-label='Increase quantity']")).click();
		driver.findElement(By.xpath("//span[@aria-label='Increase quantity']")).click();
		cart.click();
		driver.findElement(By.xpath("(//span[text()='View cart'])[1]")).click();
		
		
		
		screenshot(driver, "food.png");
		
		
		
	}
	public void screenshot(WebDriver driver,String name) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshots/"+name);
		FileHandler.copy(temp, dest);
	}


}
