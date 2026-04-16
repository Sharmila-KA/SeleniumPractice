package com.qspider.learning.Locators;



import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByAttribute {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@role='button']")).click();
		driver.findElement(By.xpath("(//input[@name='q'])[1]")).sendKeys("samsung"+Keys.ENTER);
		
		driver.findElement(By.xpath("(//div[@class='RG5Slk'])[2]")).click();
		Thread.sleep(5000);
		driver.quit();
		
		
		
	   
		
    
	
	}

}
