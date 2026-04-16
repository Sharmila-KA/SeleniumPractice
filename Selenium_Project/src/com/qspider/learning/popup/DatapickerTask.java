package com.qspider.learning.popup;


import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatapickerTask {
	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://jqueryui.com/datepicker/");
		
		driver.switchTo().frame(0);
		driver.findElement(By.id("datepicker")).click();
		
		
		
		FileInputStream fi = new FileInputStream("./testData/login.properties");
		Properties pro = new Properties();
		pro.load(fi);
		String dobMonth=pro.getProperty("month");
		String dobYear=pro.getProperty("year");
		
		
		while(true)
		{
			if(dobMonth.equals(driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText()) && dobYear.equals(driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText()))
			{ 
				driver.findElement(By.xpath("//a[text()='26']")).click();
//				Thread.sleep(2000);
				break;
			}
			else
			{
				driver.findElement(By.xpath("//span[text()='Prev']")).click();
			}
		}

		
		
		
		Thread.sleep(2000);
		driver.quit();
		
		
		
		
		
	}

}
