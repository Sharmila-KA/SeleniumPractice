package com.qspider.learning.Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class tagName {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com");
	    List<WebElement> links = driver.findElements(By.tagName("a"));
	    links.get(1).click();
//	    links.get(0).click();
		
		
    
		Thread.sleep(2000);
		driver.quit();
	}

}
