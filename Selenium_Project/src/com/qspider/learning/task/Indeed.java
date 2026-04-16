package com.qspider.learning.task;


import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;


public class Indeed {
	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://secure.indeed.com/");
		
       	String parent = driver.getWindowHandle();
       	
       	driver.findElement(By.id("login-google-button")).click();
       	driver.findElement(By.id("apple-signin-button")).click();
       	
//       	Thread.sleep(3000);
       	
       	Set<String> ids = driver.getWindowHandles();
       	ids.remove(parent);
       	
       	for (String string : ids) {
			driver.switchTo().window(string);
			if(driver.getCurrentUrl().contains("apple.com"))
			{
//				Thread.sleep(2000);
				driver.findElement(By.id("account_name_text_field")).sendKeys("Hello");
				break;
			}
		}
       			
		Thread.sleep(2000);
		driver.quit();
		
	}

}
