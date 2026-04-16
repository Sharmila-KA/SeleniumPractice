package com.qspider.learning.webElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class getDOMs {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		
		List<WebElement> tagName = driver.findElements(By.tagName("a"));
		
		for (int i = 0; i < tagName.size(); i++) {
			System.out.println( tagName.get(i).getDomAttribute("href"));	
		}
		
	    System.out.println("======================================================");
	    
	    for (int i = 0; i < tagName.size(); i++) {
			System.out.println( tagName.get(i).getDomProperty("href"));	
		}
//	    Thread.sleep(3000);
//	    driver.quit();
	}

}
