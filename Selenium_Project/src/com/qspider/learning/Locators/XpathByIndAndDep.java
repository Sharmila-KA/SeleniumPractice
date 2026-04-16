package com.qspider.learning.Locators;



import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByIndAndDep {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//span[@role='button']")).click();
		driver.findElement(By.xpath("(//input[@name='q'])[1]")).sendKeys("macbook"+Keys.ENTER);
		String text = driver.findElement(By.xpath("(//div[@class='RG5Slk'])[1]/../../div[2]/div[1]/div/div")).getText();
		System.out.println(text);
		driver.findElement(By.xpath("(//div[@class='RG5Slk'])[1]/../../../div[1]/div[2]/div/span/label/input")).click();
//		driver.findElement(By.xpath("(//div[@class='RG5Slk'])[1]/../../..")).click();
		Thread.sleep(5000);
		driver.quit();
		
		
		
	   
		
    
	
	}

}
